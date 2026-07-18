package com.young.mapper;

import com.young.pojo.EmpLog;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface EmpLogMapper {

    /**
     * 插入日志
     */
    @Insert("insert into emp_log (operate_time, operate_emp_id, class_name, method_name, method_params, return_value, cost_time) " +
            "values (#{operateTime}, #{operateEmpId}, #{className}, #{methodName}, #{methodParams}, #{returnValue}, #{costTime})")
    public void insert(EmpLog empLog);

    /**
     * 日志信息分页查询
     */
    @Select("select e.*, ee.name as operate_emp_name from emp_log e left join tlias.emp ee on e.operate_emp_id = ee.id order by operate_time desc")
    List<EmpLog> getLogPage();
}
