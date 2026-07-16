package com.young.service.impl;

import com.young.mapper.EmpMapper;
import com.young.pojo.JobOption;
import com.young.service.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class ReportServiceImpl implements ReportService {

    @Autowired
    private EmpMapper empMapper;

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

    @Override
    public List<Map<String, Object>> getEmpGenderData()
        {
        return empMapper.countEmpGenderData();
        }
}
