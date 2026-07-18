package com.young.service.impl;

import com.young.mapper.ClazzMapper;
import com.young.mapper.EmpMapper;
import com.young.mapper.StudentMapper;
import com.young.pojo.ClassStudentCount;
import com.young.pojo.JobOption;
import com.young.service.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class ReportServiceImpl implements ReportService {

    @Autowired
    private EmpMapper empMapper;

    @Autowired
    private StudentMapper studentMapper;

    @Autowired
    private ClazzMapper clazzMapper;

    /**
     * 统计各个职位的员工人数
     */
    @Override
    public JobOption getEmpJobData()
        {
        //调用mapper接口
        List<Map<String, Object>> list = empMapper.countEmpJobData();

        //组装数据
        List<Object> jobList = list.stream().map(dataMap -> dataMap.get("pos")).toList();
        List<Object> dataList = list.stream().map(dataMap -> dataMap.get("num")).toList();
        return new JobOption(jobList, dataList);
        }

    /**
     * 统计员工性别人数
     */
    @Override
    public List<Map<String, Object>> getEmpGenderData()
        {
        return empMapper.countEmpGenderData();
        }

    /**
     * 统计学员学历
     */
    @Override
    public List<Map<String, Object>> getStudentDegreeData()
        {
        return studentMapper.countStudentDegreeData();
        }

    /**
     * 班级人数统计
     */
    @Override
    public ClassStudentCount getStudentCountData()
        {
        List<Map<String, Object>> clazzList = clazzMapper.countStudentCount();
        //将统计结果封装到ClassStudentCount对象中
        List<String> clazzNameList = new ArrayList<>();
        List<Long> studentList = new ArrayList<>();
        clazzList.forEach(map -> {
            clazzNameList.add((String) map.get("name"));
            studentList.add((Long) map.get("student_count"));
        });
        return new ClassStudentCount(clazzNameList, studentList);
        }
}
