package com.ecosphere.dto.auth;

import com.ecosphere.entity.User;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AuthResponse {

    private String accessToken;
    private String refreshToken;
    private String tokenType = "Bearer";
    private long expiresIn;

    private Long userId;
    private String employeeId;
    private String email;
    private String fullName;
    private User.Role role;
    private String departmentName;
    private Long departmentId;
    private String avatarUrl;
    private Integer xpPoints;
}
