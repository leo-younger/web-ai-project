package com.young.mapper;

import com.young.pojo.Emp;
import com.young.pojo.EmpQueryParam;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;

@Mapper
public interface EmpMapper {

    //-------------------------原始分页查询---------------------
//    /**
//     * 查询总员工数
//     */
//    @Select("select count(*) from emp e left join tlias.dept d on e.dept_id = d.id")
//    public Long count();
//
//    /**
//     *查询返回的员工数据
//     */
//    @Select("select e.*,d.name deptName from emp e left join tlias.dept d on e.dept_id = d.id " +
//            "order by e.update_time desc limit #{start},#{pageSize}")
//    public List<Emp> list(Integer start,Integer pageSize);

    //@Select("select e.*,d.name deptName from emp e left join tlias.dept d on e.dept_id = d.id order by e.update_time desc")
    public List<Emp> list(EmpQueryParam empQueryParam);

    /**
     * 新增员工基本信息
     */
    @Options(useGeneratedKeys = true,keyProperty = "id")//获取到生成的主键 --主键返回
    @Insert("insert into emp(username, name, gender, phone, job, salary, image, entry_date, dept_id, create_time, update_time) " +
            "values (#{username},#{name},#{gender},#{phone},#{job},#{salary},#{image},#{entryDate},#{deptId},#{createTime},#{updateTime})")
    void insert(Emp emp);

    /**
     * 删除员工基本信息
     */
    void deleteByIds(List<Integer> ids);

    /**
     * 根据id查询员工详细信息
     */
    Emp getById(Integer id);

    /**
     * 修改员工基本信息
     */
    void updateById(Emp emp);

    /**
     * 统计员工信息
     */
    List<Map<String,Object>> countEmpJobData();

    /**
     * 统计员工性别人数
     */
    List<Map<String, Object>> countEmpGenderData();

    /**
     * 查询所有员工信息
     */
    @Select("select * from emp ")
    List<Emp> getAll();

    /**
     * 根据用户名和密码查询员工信息
     */
    @Select("select * from emp where username = #{username} and password = #{password}")
    Emp selectByUsernamePassword(Emp emp);
}
