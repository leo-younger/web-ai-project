package com.young.mapper;

import com.young.pojo.Clazz;
import com.young.pojo.ClazzQueryParam;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;

@Mapper
public interface ClazzMapper {

    /**
     * 分页查询班级列表
     */
    List<Clazz> list(ClazzQueryParam clazzQueryParam);

    /**
     * 根据id删除班级
     */
    @Delete("DELETE FROM clazz WHERE id = #{id}")
    void deleteById(Integer id);

    /**
     * 添加班级
     */
    void add(Clazz clazz);

    /**
     * 根据id查询班级
     */
    @Select("SELECT * FROM clazz WHERE id = #{id}")
    Clazz getById(Integer id);

    /**
     * 修改班级
     */
    void update(Clazz clazz);

    /**
     * 查询所有班级
     */
    @Select("SELECT * FROM clazz")
    List<Clazz> selectAll();

    /**
     * 统计各个班级的学生人数
     */
    List<Map<String, Object>> countStudentCount();
}
