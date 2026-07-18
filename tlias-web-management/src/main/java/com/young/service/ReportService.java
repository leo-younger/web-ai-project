package com.young.service;

import com.young.pojo.ClassStudentCount;
import com.young.pojo.JobOption;

import java.util.List;
import java.util.Map;

public interface ReportService {

    /**
     * 统计各个职位的员工人数
     */
    JobOption getEmpJobData();

    /**
     * 统计员工性别人数
     */
    List<Map<String, Object>> getEmpGenderData();

    /**
     * 统计学员学历
     */
    List<Map<String, Object>> getStudentDegreeData();

    /**
     * 班级人数统计
     */
    ClassStudentCount getStudentCountData();

}
