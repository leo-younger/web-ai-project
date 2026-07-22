package com.young.controller;

import com.young.anno.Log;
import com.young.pojo.PageResult;
import com.young.pojo.Result;
import com.young.pojo.Student;
import com.young.pojo.StudentQueryParam;
import com.young.service.StudentService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Slf4j
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentService studentService;
    /**
     * 分页查询学员列表
     */
    @GetMapping
    public Result page(StudentQueryParam studentQueryParam) {
        log.info("分页查询学员列表");
        PageResult<Student> pageResult = studentService.page(studentQueryParam);
        return Result.success(pageResult);
    }
    /**
     * 根据id批量删除学员
     */
    @Log
    @DeleteMapping("/{ids}")
    public Result deleteById(@PathVariable List<Integer> ids) {
        log.info("根据id删除学员：{}", ids);
        studentService.deleteByIds(ids);
        return Result.success();
    }
    /**
     * 添加学员
     */
    @Log
    @PostMapping
    public Result add(@RequestBody Student student) {
        log.info("添加学员：{}", student);
        studentService.add(student);
        return Result.success();
    }
    /**
     * 根据id查询学员
     */
    @GetMapping("/{id}")
    public Result getById(@PathVariable Integer id) {
        log.info("根据id查询学员：{}", id);
        Student student = studentService.getById(id);
        return Result.success(student);
    }
    /**
     * 修改学员
     */
    @Log
    @PutMapping
    public Result update(@RequestBody Student student) {
        log.info("修改学员：{}", student);
        studentService.update(student);
        return Result.success();
    }
    /**
     * 违纪处理
     */
    @Log
    @PutMapping("/violation/{id}/{score}")
    public Result violation(@PathVariable Integer id, @PathVariable Integer score) {
        log.info("违纪处理：{}", id);
        studentService.violation(id, score);
        return Result.success();
    }
}
