package com.young.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.young.JwtUtils;
import com.young.mapper.EmpExprMapper;
import com.young.mapper.EmpMapper;
import com.young.pojo.*;
import com.young.service.EmpLogService;
import com.young.service.EmpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class EmpServiceImpl implements EmpService {

    @Autowired
    private EmpMapper empMapper;
    @Autowired
    private EmpExprMapper empExprMapper;
    @Autowired
    private EmpLogService empLogService;
    @Autowired
    private JwtUtils jwtUtils;

    /**
     * 原始分页查询
     * @param page 页码
     * @param pageSize 每页记录数
     * @return
     */
    /*@Override
    public PageResult<Emp> page(Integer page, Integer pageSize)
        {
        //查询结果列表
        Integer start = (page - 1) * pageSize;
        List<Emp> rows = empMapper.list(start, pageSize);
        //查询总记录数
        Long total = empMapper.count();
        //封装结果
        return new PageResult<Emp>(total,rows);
        }*/

    /**
     * 使用pageHelper实现分页查询
     * <p>
     * 注意：1、SQL语句结尾不能加分号
     * 2、PageHelper仅仅对紧跟在后面的第一条查询语句进行分页查询
     */
    @Override
    public PageResult<Emp> page(EmpQueryParam empQueryParam)
        {
        //设置分页参数
        PageHelper.startPage(empQueryParam.getPage(), empQueryParam.getPageSize());
        //执行查询
        List<Emp> empList = empMapper.list(empQueryParam);
        //解析查询结果并封装
        Page<Emp> p = (Page<Emp>) empList;
        return new PageResult<>(p.getTotal(), p.getResult());
        }

    @Transactional(rollbackFor = {Exception.class})//事务管理
    @Override
    public void save(Emp emp)
        {
        try {
            //1.保存员工基本信息
            emp.setCreateTime(LocalDateTime.now());
            emp.setUpdateTime(LocalDateTime.now());
            empMapper.insert(emp);

            //2.保存工作经历信息
            List<EmpExpr> exprList = emp.getExprList();
            if (!CollectionUtils.isEmpty(exprList)) {
                exprList.forEach(empExpr -> empExpr.setEmpId(emp.getId()));
                empExprMapper.insertBatch(exprList);
            }
        } finally {
            EmpLog empLog = new EmpLog(null, emp.getId(), LocalDateTime.now(), "com.young.service.impl.EmpServiceImpl", "save", String.valueOf(emp), null, null, null);
            empLogService.insertLog(empLog);
        }
        }

    @Transactional(rollbackFor = {Exception.class})
    @Override
    public void deleteByIds(List<Integer> ids)
        {
        /**
         * 删除员工基本信息
         */
        empMapper.deleteByIds(ids);

        /**
         * 删除员工工作经历
         */
        empExprMapper.deleteByEmpId(ids);
        }

    /**
     * 根据id查询员工详细信息，数据回显
     */
    @Override
    public Emp getInfo(Integer id)
        {
        return empMapper.getById(id);
        }

    /**
     * 更新员工基本信息
     *
     * @param emp 新员工信息
     */
    @Override
    @Transactional(rollbackFor = {Exception.class})
    public void update(Emp emp)
        {
        //1.修改员工基本信息
        empMapper.updateById(emp);
        //2.修改员工工作经历
        //2.1先删除原有的工作经历
        empExprMapper.deleteByEmpId(Arrays.asList(emp.getId()));
        //2.2再添加新的工作经历信息
        Integer empId = emp.getId();
        List<EmpExpr> exprList = emp.getExprList();
        if (!exprList.isEmpty()) {
            exprList.forEach(expr -> expr.setEmpId(empId));
            empExprMapper.insertBatch(exprList);
        }
        }

    /**
     * 查询所有员工
     */
    @Override
    public List<Emp> getAll()
        {
        return empMapper.getAll();
        }

    /**
     * 登录
     * @param emp 登录参数
     * @return 登录信息
     */
    @Override
    public LoginInfo login(Emp emp)
        {
        Emp emp1 = empMapper.selectByUsernamePassword(emp);
        if (emp1 != null)
        {
            Map<String, Object> map = new HashMap<>();
            map.put("id", emp1.getId());
            map.put("username", emp1.getUsername());
            String token = jwtUtils.generateToken(map);
            return new LoginInfo(emp1.getId(), emp1.getUsername(), emp1.getName(), token);
        }
        return null;
        }
}
