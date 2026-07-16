package com.young.mapper;

import com.young.pojo.EmpExpr;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface EmpExprMapper {
    /**
     * 批量插入工作经历
     *
     * @param exprList 工作经历集合
     */
    void insertBatch(List<EmpExpr> exprList);

    /**
     * 删除员工工作经历
     *
     * @param empIds empId集合
     */
    void deleteByEmpId(List<Integer> empIds);
}
