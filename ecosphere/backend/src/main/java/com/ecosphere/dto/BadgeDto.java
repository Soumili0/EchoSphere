package com.ecosphere.dto;

import com.ecosphere.entity.Badge;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class BadgeDto {
    private Long id;

    @NotBlank
    private String name;

    private String description;
    private String iconUrl;

    @NotNull
    private Badge.UnlockRule unlockRule;

    @Min(0)
    private Integer ruleValue;

    private String category;
    private Badge.Status status;
    private Integer awardedCount;
}
