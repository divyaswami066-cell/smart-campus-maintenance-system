package com.campus.maintenance.dto;
import jakarta.validation.constraints.*;
public record RequestCreateDto(@NotBlank @Size(max=150) String title,@NotBlank String description,@NotBlank @Pattern(regexp="LOW|MEDIUM|HIGH") String priority,@NotNull Long userId,@NotNull Long assetId) {}
