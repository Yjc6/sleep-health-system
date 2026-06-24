package com.sleep.helper.interceptor;

import com.sleep.helper.common.Constant;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class AdminInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        Object admin = request.getSession().getAttribute(Constant.ADMIN_SESSION);
        // 排除登录页面和登录接口
        String path = request.getRequestURI();
        if (path.contains("/admin/login") || path.contains("/admin/doLogin")) {
            return true;
        }
        if (admin == null) {
            response.sendRedirect(request.getContextPath() + "/admin/login");
            return false;
        }
        return true;
    }
}
