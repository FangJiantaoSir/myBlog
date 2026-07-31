package cn.itFang.util;

import pojo.system.SysUser;

public class AuthContextUtil {
    private static final ThreadLocal<SysUser> threadLocal = new ThreadLocal<>();

    // 存完整登录用户
    public static void set(SysUser sysUser){
        threadLocal.set(sysUser);
    }
    // 获取
    public static SysUser get(){
        return threadLocal.get();
    }
    // 清除
    public static void remove(){
        threadLocal.remove();
    }

}