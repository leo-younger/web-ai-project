package com.young.service;

import com.young.pojo.EmpLog;
import com.young.pojo.PageResult;

public interface EmpLogService {

    /**
     * 插入日志
     */
    public void insertLog(EmpLog empLog);


    /**
     * 日志信息分页查询
     */
    PageResult<EmpLog> getLogPage(Integer page, Integer pageSize);
}