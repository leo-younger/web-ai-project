package com.young.controller;

import com.young.anno.Log;
import com.young.pojo.Dept;
import com.young.pojo.Result;
import com.young.service.DeptService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RequestMapping("/depts")
@RestController
public class DeptController {

    @Autowired
    private DeptService deptService;

    //@RequestMapping(value = "/depts",method = RequestMethod.GET)//method:请求指定方式

    /**
     * 查询部门
     *
     * @return
     */
    @GetMapping
    public Result list()
        {
        //System.out.println("查询全部部门数据");
        log.info("查询全部部门数据");
        List<Dept> deptList = deptService.findAll();
        return Result.success(deptList);
        }

    /**
     * 删除部门 @RequestParam(如果前端传递的请求参数名和服务器端犯法形参名一致可省略注解)
     */
    @Log
    @DeleteMapping
    public Result delete(@RequestParam("id") Integer id)
        {
        //System.out.println("根据id删除部门：" + id);
        log.info("根据id删除部门：{}",id);
        deptService.deleteById(id);
        return Result.success();
        }

    /**
     * 新增部门
     */
    @Log
    @PostMapping
    public Result add(@RequestBody Dept dept)
        {
        //System.out.println("添加部门：" + dept);
        log.info("添加部门：{}",dept);
        deptService.add(dept);
        return Result.success();
        }

    /**
     * 根据id查询部门,如果路径参数名和方法形参名一致可省略注解后的参数名
     */
    @GetMapping("/{id}")
    public Result getInfo(@PathVariable Integer id)
        {
        //System.out.println("根据id查询部门数据："+id);
        log.info("根据id查询部门数据：{}",id);
        Dept dept = deptService.getInfo(id);
        return Result.success(dept);
        }

    /**
     * 修改部门数据
     */
    @Log
    @PutMapping
    public Result update(@RequestBody Dept dept)
        {
        //System.out.println("修改部门数据："+dept);
        log.info("修改部门数据：{}",dept);
        deptService.update(dept);
        return Result.success();
        }


}
