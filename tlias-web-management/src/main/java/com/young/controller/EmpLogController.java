package com.young.controller;

import com.young.pojo.EmpLog;
import com.young.pojo.PageResult;
import com.young.pojo.Result;
import com.young.service.EmpLogService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@Slf4j
@RequestMapping("/log")
public class EmpLogController {

    @Autowired
    private EmpLogService empLogService;
    /**
     * 日志信息分页查询
     */
    @GetMapping("/page")
    public Result logPage(Integer page, Integer pageSize) {
        log.info("日志信息分页查询：{} 页 {} 条", page, pageSize);
        PageResult<EmpLog> empLogList = empLogService.getLogPage(page, pageSize);
        return Result.success(empLogList);
    }
}
