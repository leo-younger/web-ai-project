package com.young.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.young.mapper.StudentMapper;
import com.young.pojo.PageResult;
import com.young.pojo.Student;
import com.young.pojo.StudentQueryParam;
import com.young.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {
    @Autowired
    private StudentMapper studentMapper;

    /**
     * 根据查询条件分页查询学员信息
     */
    @Override
    public PageResult<Student> page(StudentQueryParam studentQueryParam)
        {
        //设置pageHelper分页参数
        PageHelper.startPage(studentQueryParam.getPage(), studentQueryParam.getPageSize());
        //解析并封装对象
        List<Student> students = studentMapper.page(studentQueryParam);
        Page<Student> pageStudent = (Page<Student>) students;
        return new PageResult<>(pageStudent.getTotal(), pageStudent.getResult());
        }

    /**
     * 根据id删除学员
     */
    @Override
    public void deleteByIds(List<Integer> ids)
        {
        studentMapper.deleteByIds(ids);
        }

    @Override
    public void add(Student student)
        {
        //添加修改时间
        student.setCreateTime(LocalDateTime.now());
        student.setUpdateTime(LocalDateTime.now());
        studentMapper.add(student);
        }

    @Override
    public Student getById(Integer id)
        {
        return studentMapper.getById(id);
        }

    @Override
    public void update(Student student)
        {
        //添加修改时间
        student.setUpdateTime(LocalDateTime.now());
        studentMapper.update(student);
        }

    @Override
    public void violation(Integer id, Integer score)
        {
        studentMapper.violation(id, score, LocalDateTime.now());
        }
}
