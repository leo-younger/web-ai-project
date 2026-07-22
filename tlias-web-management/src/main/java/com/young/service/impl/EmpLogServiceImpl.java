package com.young.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.young.mapper.EmpLogMapper;
import com.young.pojo.EmpLog;
import com.young.pojo.PageResult;
import com.young.service.EmpLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;


@Service
public class EmpLogServiceImpl implements EmpLogService {

    @Autowired
    private EmpLogMapper empLogMapper;

    /**
     * 插入日志
     */
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    @Override
    public void insertLog(EmpLog empLog)
        {
        empLogMapper.insert(empLog);
        }

    /**
     * 分页查询日志
     */

    @Override
    public PageResult<EmpLog> getLogPage(Integer page, Integer pageSize)
        {
        //设置pageHelper参数
        PageHelper.startPage(page, pageSize);
        List<EmpLog> empLogs = empLogMapper.getLogPage();
        Page<EmpLog> empLogPage = (Page<EmpLog>) empLogs;
        return new PageResult<>(empLogPage.getTotal(), empLogPage.getResult());

        }
}