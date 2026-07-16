package com.young.mapper;

import com.young.pojo.Dept;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface DeptMapper {

    /**
     * 查询返回所有数据
     */
    @Select("select dept.id, name, create_time, update_time from dept order by update_time desc")
    List<Dept> findAll();

    /**
     * 根据id删除部门
     *
     * @param id
     */
    @Delete("delete from dept where id = #{id}")
    void deleteById(Integer id);

    /**
     * 新增部门
     *
     * @param dept
     */
    @Insert("insert into dept(name, create_time, update_time) VALUES (#{name},#{createTime},#{updateTime})")
    void add(Dept dept);

    @Select("select dept.id, dept.name, dept.create_time, dept.update_time from dept where id = #{id}")
    Dept getInfo(Integer id);

    @Update("update dept set name = #{name},update_time= #{updateTime} where id = #{id} ")
    void update(Dept dept);
}
