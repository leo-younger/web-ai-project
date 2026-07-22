package com.young.controller;

import com.young.pojo.Emp;
import com.young.pojo.LoginInfo;
import com.young.pojo.Result;
import com.young.service.EmpService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
public class LoginController {
    @Autowired
    private EmpService empService;

    /**
     * 登录认证
     */
    @PostMapping("/login")
    public Result login(@RequestBody Emp emp)
        {
        log.info("登录认证：{}", emp);
        LoginInfo loginInfo = empService.login(emp);
        if (loginInfo != null) {
            return Result.success(loginInfo);
        }
        return Result.error("用户名或密码错误");
        }
}
