package com.firstclub.discount.security;

import com.firstclub.discount.config.DiscountAdminProperties;
import com.firstclub.discount.exception.UnauthorizedException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class AdminApiKeyInterceptor implements HandlerInterceptor {

    public static final String ADMIN_API_KEY_HEADER = "X-Admin-Api-Key";

    private final DiscountAdminProperties adminProperties;

    public AdminApiKeyInterceptor(DiscountAdminProperties adminProperties) {
        this.adminProperties = adminProperties;
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        String provided = request.getHeader(ADMIN_API_KEY_HEADER);
        String expected = adminProperties.apiKey();
        if (expected == null || expected.isBlank()) {
            throw new UnauthorizedException("Admin API key is not configured");
        }
        if (provided == null || !expected.equals(provided)) {
            throw new UnauthorizedException("Invalid or missing admin API key");
        }
        return true;
    }
}
