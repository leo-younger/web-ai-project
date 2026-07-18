package com.young.controller;

import com.young.pojo.ClassStudentCount;
import com.young.pojo.JobOption;
import com.young.pojo.Result;
import com.young.service.ReportService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/report")
public class ReportController {

    @Autowired
    private ReportService reportService;

    /**
     * 统计各个职位的员工人数
     */
    @GetMapping("/empJobData")
    public Result getEmpJobData()
        {
        log.info("统计各个职位员工人数");
        JobOption jobOption = reportService.getEmpJobData();
        return Result.success(jobOption);
        }

    /**
     * 统计员工性别人数
     */
    @GetMapping("/empGenderData")
    public Result getEmpGenderData()
        {
            log.info("统计员工性别人数");
            List<Map<String,Object>> genderList = reportService.getEmpGenderData();
            return Result.success(genderList);
        }
    /**
     * 统计学员学历
     */
    @GetMapping("/studentDegreeData")
    public Result getStudentDegreeData()
        {
        log.info("统计学员学历");
        List<Map<String,Object>> classList = reportService.getStudentDegreeData();
        return Result.success(classList);
        }
    /**
     * 班级人数统计
     */
    @GetMapping("/studentCountData")
    public Result getStudentCountData()
        {
        log.info("班级人数统计");
        ClassStudentCount classStudentCount = reportService.getStudentCountData();
        return Result.success(classStudentCount);
        }
}
