package com.young.aop;

import com.young.JwtUtils;
import com.young.pojo.EmpLog;
import com.young.service.EmpLogService;
import com.young.utils.ThreadLocalUtils;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Arrays;

/**
 * 操作日志AOP切面
 * 拦截所有标注了 @Log 注解的Controller方法，自动记录增删改操作日志
 * @author Young
 */
@Slf4j
@Component
@Aspect
public class LogAspect {

    @Autowired
    private EmpLogService empLogService;

    @Autowired
    private JwtUtils jwtUtils;

    /**
     * 环绕通知：拦截所有标注 @Log 注解的方法
     * 记录操作时间、操作人、类名、方法名、参数、返回值、耗时
     */
    @Around("@annotation(com.young.anno.Log)")
    public Object recordLog(ProceedingJoinPoint joinPoint) throws Throwable {
        // 记录方法开始执行时间
        long begin = System.currentTimeMillis();

        // 执行目标方法（即原始的增删改操作）
        Object result = joinPoint.proceed();

        // 记录方法执行结束时间，计算耗时
        long end = System.currentTimeMillis();

        // 构建日志对象，填充各字段
        EmpLog empLog = new EmpLog();
        empLog.setOperateTime(LocalDateTime.now());                       // 操作时间
        empLog.setOperateEmpId(ThreadLocalUtils.get());                        // 操作人ID（从JWT中解析）
        empLog.setClassName(joinPoint.getSignature().getDeclaringTypeName()); // 类全限定名
        empLog.setMethodName(joinPoint.getSignature().getName());         // 方法名
        empLog.setMethodParams(Arrays.toString(joinPoint.getArgs()));     // 方法参数
        empLog.setReturnValue(String.valueOf(result));                    // 返回值
        empLog.setCostTime(end - begin);                                  // 耗时（毫秒）

        // 调用日志服务，将日志写入数据库
        empLogService.insertLog(empLog);
        log.info("操作日志记录成功：{}.{}", empLog.getClassName(), empLog.getMethodName());

        return result;
    }

}
