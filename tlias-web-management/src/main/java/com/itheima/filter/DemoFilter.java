package com.itheima.filter;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.web.servlet.ServletComponentScan;
import java.io.IOException;



//@WebFilter(urlPatterns = "/*")// 拦截所有请求
@Slf4j
public class DemoFilter implements Filter {
    // 初始化 web服务器启动的时候执行一次
    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        log.info("init初始化方法");
    }

    //拦截到请求之后执行  很多次
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        log.info("拦截到请求");
        //放行
        chain.doFilter(request, response);
    }

    // 销毁 web服务器关闭的时候执行一次
    @Override
    public void destroy() {
        log.info("destroy销毁方法");
    }
}
