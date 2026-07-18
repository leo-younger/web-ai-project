package com.young.mapper;

import com.young.pojo.Student;
import com.young.pojo.StudentQueryParam;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Mapper
public interface StudentMapper {

    /**
     * 根据查询条件分页查询学员信息
     *
     * @param studentQueryParam 查询条件
     * @return 学员信息列表
     */
    List<Student> page(StudentQueryParam studentQueryParam);

    /**
     * 根据id删除学员
     */
    void deleteByIds(List<Integer> ids);

    /**
     * 添加学员
     */
    void add(Student student);

    /**
     * 根据id查询学员
     */
    @Select("SELECT * FROM student WHERE id = #{id}")
    Student getById(Integer id);

    /**
     * 修改学员
     */
    void update(Student student);

    /**
     * 违纪处理
     */
    @Update("UPDATE student SET violation_score = violation_score + #{score}, violation_count = violation_count + 1, update_time = #{now} WHERE id = #{id}")
    void violation(Integer id, Integer score, LocalDateTime now);

    /**
     * 统计学员学历
     */
    List<Map<String, Object>> countStudentDegreeData();

}
