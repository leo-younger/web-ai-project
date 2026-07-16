package com.young.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.young.mapper.ClazzMapper;
import com.young.pojo.Clazz;
import com.young.pojo.ClazzQueryParam;
import com.young.pojo.PageResult;
import com.young.service.ClazzService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class ClazzServiceImpl implements ClazzService {

    @Autowired
    private ClazzMapper clazzMapper;

    /**
     * 分页查询班级列表
     */
    @Override
    public PageResult<Clazz> page(ClazzQueryParam clazzQueryParam)
        {
        //设置分页参数
        PageHelper.startPage(clazzQueryParam.getPage(), clazzQueryParam.getPageSize());
        //执行查询
        List<Clazz> list = clazzMapper.list(clazzQueryParam);
        Page<Clazz> page = (Page<Clazz>) list;
        //遍历集合设置status
        if (!list.isEmpty()) {
            LocalDate today = LocalDate.now();
            list.forEach(clazz ->
            {
                if (today.isBefore(clazz.getBeginDate())) {
                    clazz.setStatus("未开班");
                } else if (today.isAfter(clazz.getEndDate())) {
                    clazz.setStatus("已结课");
                } else {
                    clazz.setStatus("在读中");
                }
            });
        }
        //解析查询结果并封装
        return new PageResult<Clazz>(page.getTotal(), page.getResult());
        }

    /**
     * 根据id删除班级
     */
    @Override
    public void deleteById(Integer id)
        {
        clazzMapper.deleteById(id);
        }

    /**
     * 添加班级
     */
    @Override
    public void add(Clazz clazz)
        {
        //添加修改时间
        clazz.setCreateTime(LocalDateTime.now());
        clazz.setUpdateTime(LocalDateTime.now());
        clazzMapper.add(clazz);
        }

    /**
     * 根据id查询班级
     */
    @Override
    public Clazz getById(Integer id)
        {
        return clazzMapper.getById(id);
        }

    @Override
    public void update(Clazz clazz)
        {
        //添加修改时间
        clazz.setUpdateTime(LocalDateTime.now());
        clazzMapper.update(clazz);
        }

    @Override
    public List<Clazz> list()
        {
        return clazzMapper.selectAll();
        }

}
