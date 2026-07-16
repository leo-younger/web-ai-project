package com.young.service;

import com.young.pojo.Clazz;
import com.young.pojo.ClazzQueryParam;
import com.young.pojo.PageResult;

import java.util.List;

public interface ClazzService {

    /**
     * 分页查询班级列表
     */
    PageResult<Clazz> page(ClazzQueryParam clazzQueryParam);

    /**
     * 根据id删除班级
     */
    void deleteById(Integer id);

    /**
     * 添加班级
     */
    void add(Clazz clazz);

    /**
     * 根据id查询班级
     */
    Clazz getById(Integer id);

    /**
     * 修改班级
     */
    void update(Clazz clazz);

    /**
     * 查询所有班级
     */
    List<Clazz> list();

}
