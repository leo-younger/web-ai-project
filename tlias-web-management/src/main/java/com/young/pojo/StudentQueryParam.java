package com.young.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class StudentQueryParam {
    /**
     * 学员姓名
     */
    private String name;
    /**
     * 学员性别
     */
    private Integer degree;
    /**
     * 班级ID
     */
    private Integer clazzId;
    /**
     * 分页查询页码
     */
    private Integer page = 1;
    /**
     * 分页查询每页记录数
     */
    private Integer pageSize = 10;
}
