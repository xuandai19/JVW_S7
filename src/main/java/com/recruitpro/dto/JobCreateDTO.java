package com.recruitpro.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class JobCreateDTO {

    @NotBlank(message = "Job title is required")
    private String title;

    @Valid
    @NotNull(message = "Company information is required")
    private CompanyDTO company;

    @Min(value = 0, message = "Salary min must be greater than or equal to 0")
    private Integer salaryMin;

    @Min(value = 0, message = "Salary max must be greater than or equal to 0")
    private Integer salaryMax;
}