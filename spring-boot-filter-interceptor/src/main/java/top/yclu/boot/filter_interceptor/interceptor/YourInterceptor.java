package top.yclu.boot.filter_interceptor.interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
@Slf4j
public class YourInterceptor implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        String requestURI = request.getRequestURI();
        log.info("YourInterceptor preHandle:{}",requestURI);
//        LocalDateTime beginTime = LocalDateTime.now();
        Long beginTime = System.currentTimeMillis();
        request.setAttribute("beginTime",beginTime);

        return true;
    }
    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) throws Exception {
//        String beginTime = request.getAttribute("beginTime").toString();
        Long beginTime = (long)request.getAttribute("beginTime");
        log.info("beginTime",beginTime);
//        LocalDateTime endTime = LocalDateTime.now();
        Long endTime = System.currentTimeMillis();
        String requestURI = request.getRequestURI();
//        log.info("拦截器执行结束：{}，{}",requestURI,endTime);
        log.info("拦截器执行结束：{}，耗时{}ms",requestURI,endTime - beginTime);
    }

}