package com.example.Dealer.Vehicle_Inventory.inventory.security;

import com.example.Dealer.Vehicle_Inventory.inventory.exception.AdminRoleRequiredException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class AdminInterceptor implements HandlerInterceptor {

    private static final String ROLE_HEADER = "X-Role";
    private static final String GLOBAL_ADMIN_ROLE = "GLOBAL_ADMIN";

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        String role = request.getHeader(ROLE_HEADER);
        if (!GLOBAL_ADMIN_ROLE.equals(role)) {
            throw new AdminRoleRequiredException("GLOBAL_ADMIN role is required");
        }
        return true;
    }
}
