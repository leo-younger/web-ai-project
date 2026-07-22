package com.young.controller;

import com.young.anno.Log;
import com.young.pojo.Result;
import com.young.utils.AliyunOSSOperator;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@Slf4j
@RestController
public class UploadController {
    /**
     * 本地磁盘存储方案
     */
    /*@PostMapping("/upload")
    public Result upload(String name, Integer age, MultipartFile file) throws IOException
        {
            log.info("接收参数：{}，{}，{}",name,age,file);
            //获取文件名
        String originalFilename = file.getOriginalFilename();
        //保存文件
        file.transferTo(new File("D/images/"+originalFilename));
            return Result.success();
        }*/

    @Autowired
    private AliyunOSSOperator aliyunOSSOperator;

    /**
     * 文件上传
     */
    @Log
    @PostMapping("/upload")
    public Result upload(MultipartFile file) throws Exception
        {
        log.info("文件上传：{}", file.getOriginalFilename());
        //将文件交给OSS存储管理
        String url = aliyunOSSOperator.upload(file.getBytes(), file.getOriginalFilename());
        log.info("文件上传OSS，url：{}",url);

        return Result.success(url);
        }
}
