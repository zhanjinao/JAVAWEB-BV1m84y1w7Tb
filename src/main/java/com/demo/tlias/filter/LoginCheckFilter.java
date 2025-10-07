package com.demo.tlias.filter;

import com.alibaba.fastjson.JSONObject;
import com.demo.tlias.pojo.Result;
import com.demo.tlias.utils.JwtUtils;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.StringUtils;

import java.io.IOException;


@Slf4j
//@WebFilter(urlPatterns = "/*")
public class LoginCheckFilter implements Filter {
    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        HttpServletRequest req=(HttpServletRequest)servletRequest;
        HttpServletResponse resp=(HttpServletResponse)servletResponse;

//      获取url
        String url =req.getRequestURL().toString();
        log.info("url :{}",url);
//       判断是否为登录
        if(url.contains("login")){
            log.info("login放行");
            filterChain.doFilter(servletRequest,servletResponse);
            return;
        }
//       获取请求头的token
        String jwt = req.getHeader("token");
//       判断jwt是否存在
        if(!StringUtils.hasLength(jwt)){
            log.info("token is empty");
            Result error =Result.error("NOT_LOGIN");
            //手动转换 对象转成json
            String notLogin=JSONObject.toJSONString(error);
            resp.getWriter().write(notLogin);
            return;
        }
//        校验jwt,没有异常则正常，失败则token有问题
        try {
            JwtUtils.parseJwt(jwt);
        } catch (Exception e) {
            e.printStackTrace();
            log.info("jwt parse error");
            Result error =Result.error("NOT_LOGIN");
            //手动转换 对象转成json
            String notLogin=JSONObject.toJSONString(error);
            resp.getWriter().write(notLogin);
            return;
        }

//        放行
        log.info("jwt parse success");
        filterChain.doFilter(servletRequest,servletResponse);
    }
}
