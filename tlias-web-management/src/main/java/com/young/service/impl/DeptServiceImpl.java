package com.young.service.impl;

import com.young.mapper.DeptMapper;
import com.young.pojo.Dept;
import com.young.service.DeptService;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class DeptServiceImpl implements DeptService {

    @Autowired
    private DeptMapper deptMapper;

    @Override
    public List<Dept> findAll()
        {
        return deptMapper.findAll();
        }

    @Override
    public void deleteById(Integer id)
        {
            deptMapper.deleteById(id);
        }

    @Override
    public void add(Dept dept)
        {
        /**
         * 添加其他数据
         */
        dept.setCreateTime(LocalDateTime.now());
        dept.setUpdateTime(LocalDateTime.now());
        deptMapper.add(dept);
        }

    @Override
    public Dept getInfo(Integer id)
        {
        return deptMapper.getInfo(id);
        }

    @Override
    public void update(Dept dept)
        {
        /**
         * 添加其他数据
         */
        dept.setUpdateTime(LocalDateTime.now());
        deptMapper.update(dept);
        }
}
