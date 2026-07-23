package com.ecosphere.dto;

import com.ecosphere.entity.Reward;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.time.LocalDate;

@Data
public class RewardDto {
    private Long id;

    @NotBlank
    private String name;

    private String description;

    @Min(1)
    private Integer pointsRequired;

    @Min(0)
    private Integer stock;

    private String imageUrl;
    private String category;
    private LocalDate expiryDate;
    private Reward.Status status;
}
