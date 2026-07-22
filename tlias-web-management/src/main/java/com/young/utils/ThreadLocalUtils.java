package com.young.utils;

/**
 * ThreadLocal工具类
 * 用于在同一请求线程中存取当前登录员工的ID
 * @author Young
 */
public class ThreadLocalUtils {

    private static final ThreadLocal<Integer> EMP_ID = new ThreadLocal<>();

    /**
     * 存入当前员工ID
     */
    public static void set(Integer empId) {
    EMP_ID.set(empId);
    }

    /**
     * 获取当前员工ID
     */
    public static Integer get() {
    return EMP_ID.get();
    }

    /**
     * 移除当前线程数据，防止内存泄漏
     */
    public static void remove() {
    EMP_ID.remove();
    }
}
