package com.young.exception;

import com.young.pojo.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler
    public Result handleException(Exception e)
        {
        log.error("程序出错了", e);
        return Result.error("出错啦，请联系管理员~");
        }

    @ExceptionHandler
    public Result handleDuplicateKeyException(DuplicateKeyException e)
        {
        log.error("程序出错了~", e);
        String message = e.getMessage();
        int i = message.indexOf("Duplicate entry");
        String substring = message.substring(i);
        String[] split = substring.split(" ");
        return Result.error(split[2] + "已存在");
        }
}
