package com.demo.tlias.interceptor;

import com.alibaba.fastjson.JSONObject;
import com.demo.tlias.pojo.Result;
import com.demo.tlias.utils.JwtUtils;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

@Component
@Slf4j
public class LoginCheckInterceptor implements HandlerInterceptor {
    @Override   //目标资源方法运行前执行，返回true则放行，否则拦截
    public boolean preHandle(HttpServletRequest req, HttpServletResponse resp, Object handler) throws Exception {

//      获取url
        String url =req.getRequestURL().toString();
        log.info("url :{}",url);
//       判断是否为登录
        if(url.contains("login")){
            log.info("login放行");
            return true;
        }
//       获取请求头的token
        String jwt = req.getHeader("token");
//       判断jwt是否存在
        if(!StringUtils.hasLength(jwt)){
            log.info("token is empty");
            Result error =Result.error("NOT_LOGIN");
            //手动转换 对象转成json
            String notLogin= JSONObject.toJSONString(error);
            resp.getWriter().write(notLogin);
            return false;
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
            return false;
        }

//        放行
        log.info("jwt parse success");
        return true;
    }

    @Override   //目标资源放行后运行
    public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler, ModelAndView modelAndView) throws Exception {
        HandlerInterceptor.super.postHandle(request, response, handler, modelAndView);
    }

    @Override //视图渲染完毕后运行，最后运行
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) throws Exception {
        System.out.println("LoginCheckInterceptor afterCompletion");
    }
}
