package com.young.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ClassStudentCount {
    /**
     * 班级列表
     */
    private List<String> clazzList;
    /**
     * 每班人数列表
     */
    private List<Long> dataList;
}
