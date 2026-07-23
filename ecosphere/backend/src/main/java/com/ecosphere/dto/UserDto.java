package com.ecosphere.dto;

import com.ecosphere.entity.User;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class UserDto {
    private Long id;
    private String employeeId;
    private String firstName;
    private String lastName;
    private String fullName;
    private String email;
    private User.Role role;
    private Long departmentId;
    private String departmentName;
    private String jobTitle;
    private User.Gender gender;
    private LocalDate dateOfJoining;
    private String phone;
    private String avatarUrl;
    private Integer xpPoints;
    private Integer redeemablePoints;
    private Boolean isActive;
    private LocalDateTime createdAt;
}
