package com.young.service;

import com.young.pojo.PageResult;
import com.young.pojo.Student;
import com.young.pojo.StudentQueryParam;

import java.util.List;

public interface StudentService {

    /**
     * 根据查询条件分页查询学员信息
     */
    PageResult<Student> page(StudentQueryParam studentQueryParam);

    /**
     * 根据id删除学员
     */
    void deleteByIds(List<Integer> ids);

    /**
     * 添加学员
     */
    void add(Student student);

    /**
     * 根据id查询学员
     */
    Student getById(Integer id);

    /**
     * 修改学员
     */
    void update(Student student);

    /**
     * 违纪处理
     */
    void violation(Integer id, Integer score);
}
