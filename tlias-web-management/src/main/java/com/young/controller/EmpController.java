package com.young.controller;

import com.young.anno.Log;
import com.young.pojo.Emp;
import com.young.pojo.EmpQueryParam;
import com.young.pojo.PageResult;
import com.young.pojo.Result;
import com.young.service.EmpService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RequestMapping("/emps")
@RestController
public class EmpController {

    @Autowired
    private EmpService empService;

    /**
     * 分页查询
     */
    @GetMapping
    public Result page(EmpQueryParam empQueryParam)
        {
        log.info("分页查询：{}", empQueryParam);
        PageResult<Emp> pageResult = empService.page(empQueryParam);
        return Result.success(pageResult);
        }

    /**
     * 新增员工
     */
    @Log
    @PostMapping
    public Result save(@RequestBody Emp emp)
        {
        log.info("新增员工：{}", emp);
        empService.save(emp);
        return Result.success();
        }

    /**
     * 根据id批量删除员工
     */
    @Log
    @DeleteMapping
    public Result delete(@RequestParam List<Integer> ids)
        {
        log.info("根据id批量删除员工：{}", ids);
        empService.deleteByIds(ids);
        return Result.success();
        }

    /**
     * 根据id查询员工的详细信息
     */
    @GetMapping("/{id}")
    public Result getInfo(@PathVariable Integer id)
        {
            log.info("根据id查询员工的详细信息");
            Emp emp = empService.getInfo(id);
            return Result.success(emp);
        }

    /**
     * 修改员工
     */
    @Log
    @PutMapping
    public Result update(@RequestBody Emp emp)
        {
            log.info("修改员工：{}",emp);
            empService.update(emp);
            return Result.success();
        }

    /**
     * 查询所有员工
     */
    @GetMapping("/list")
    public Result getAll()
        {
        log.info("查询所有员工");
        List<Emp> empList = empService.getAll();
        return Result.success(empList);
        }
}
