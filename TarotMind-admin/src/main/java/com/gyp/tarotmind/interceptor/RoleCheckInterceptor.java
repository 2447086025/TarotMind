package com.gyp.tarotmind.interceptor;

import com.gyp.tarotmind.annotation.RequireRole;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;

import java.util.Arrays;

@Slf4j
@Component
public class RoleCheckInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        if (!(handler instanceof HandlerMethod)) {
            return true;
        }

        HandlerMethod handlerMethod = (HandlerMethod) handler;
        RequireRole requireRole = handlerMethod.getMethodAnnotation(RequireRole.class);

        if (requireRole == null) {
            requireRole = handlerMethod.getBeanType().getAnnotation(RequireRole.class);
        }

        if (requireRole == null) {
            return true;
        }

        String[] requiredRoles = requireRole.value();
        if (requiredRoles.length == 0) {
            return true;
        }

        Object roleObj = request.getAttribute("role");
        if (roleObj == null) {
            log.warn("用户角色信息缺失，拒绝访问");
            sendError(response, 403, "未获取到用户角色信息");
            return false;
        }

        String userRole = roleObj.toString();
        boolean hasPermission = Arrays.asList(requiredRoles).contains(userRole);

        if (!hasPermission) {
            log.warn("用户角色 {} 无权访问该接口，需要角色: {}", userRole, Arrays.toString(requiredRoles));
            sendError(response, 403, requireRole.message());
            return false;
        }

        log.debug("角色验证通过: userRole={}, requiredRoles={}", userRole, Arrays.toString(requiredRoles));
        return true;
    }

    private void sendError(HttpServletResponse response, int code, String message) throws Exception {
        response.setContentType("application/json;charset=UTF-8");
        response.setStatus(code);
        response.getWriter().write(
                String.format("{\"code\":%d,\"message\":\"%s\",\"data\":null}", code, message)
        );
    }
}
