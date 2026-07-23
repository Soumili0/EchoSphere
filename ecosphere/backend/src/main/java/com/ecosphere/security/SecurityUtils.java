package com.ecosphere.security;

import com.ecosphere.entity.User;
import com.ecosphere.exception.UnauthorizedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

public class SecurityUtils {

    private SecurityUtils() {}

    public static User getCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !authentication.isAuthenticated()) {
            throw new UnauthorizedException("No authenticated user found");
        }
        Object principal = authentication.getPrincipal();
        if (principal instanceof User user) {
            return user;
        }
        throw new UnauthorizedException("Invalid authentication principal");
    }

    public static Long getCurrentUserId() {
        return getCurrentUser().getId();
    }

    public static String getCurrentUserEmail() {
        return getCurrentUser().getEmail();
    }

    public static User.Role getCurrentUserRole() {
        return getCurrentUser().getRole();
    }

    public static boolean hasRole(User.Role role) {
        try {
            return getCurrentUserRole() == role;
        } catch (Exception e) {
            return false;
        }
    }

    public static boolean isAdminOrAbove() {
        User.Role role = getCurrentUserRole();
        return role == User.Role.SUPER_ADMIN || role == User.Role.ADMIN;
    }

    public static boolean isEsgManager() {
        return getCurrentUserRole() == User.Role.ESG_MANAGER;
    }
}
