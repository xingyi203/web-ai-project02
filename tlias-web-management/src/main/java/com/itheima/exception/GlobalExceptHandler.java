package com.itheima.exception;

import com.itheima.pojo.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * 全局异常处理器
 */
@Slf4j
@RestControllerAdvice
public class GlobalExceptHandler {

    @ExceptionHandler //异常处理方法
    public Result handleException(Exception e) {
        log.error("程序发生异常:{}", e);
        return Result.error("【出错】,请联系管理员");
    }

    @ExceptionHandler
    public Result handDuplicateKeyException(DuplicateKeyException e) {
        log.error("程序发生异常:{}", e);
//       //获取错误信息
        String message = e.getMessage();
        //截取错误信息
        int i = message.indexOf("Duplicate entry");
        //截取字符串
        String errMsg = message.substring(i);
        //获取错误字段
        String[] arr = errMsg.split(" ");
        //返回结果
        return Result.error(arr[2] + "已存在");


    }
}
