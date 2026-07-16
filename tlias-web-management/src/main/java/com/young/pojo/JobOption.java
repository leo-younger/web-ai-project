package com.young.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class JobOption {
    /**
     * 职位列表
     */
    private List jobList;
    /**
     * 人数列表
     */
    private List dataList;

}
