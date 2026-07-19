package com.young.service;

import com.young.pojo.Emp;
import com.young.pojo.EmpQueryParam;
import com.young.pojo.LoginInfo;
import com.young.pojo.PageResult;

import java.util.List;

public interface EmpService {
    /**
     * 分页查询
     */
    PageResult<Emp> page(EmpQueryParam empQueryParam);

    /**
     * 新增员工
     * @param emp 员工信息
     */
    void save(Emp emp);

    /**
     *根据id批量删除员工
     * @param ids 员工id
     */
    void deleteByIds(List<Integer> ids);

    /**
     * 根据id查询员工详细信息
     */
    Emp getInfo(Integer id);

    /**
     * 修改员工信息
     * @param emp 新员工信息
     */
    void update(Emp emp);

    /**
     * 查询所有员工
     */
    List<Emp> getAll();

    /**
     * 登录
     * @param emp 员工信息
     */
    LoginInfo login(Emp emp);
}
