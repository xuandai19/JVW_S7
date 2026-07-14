package com.recruitpro.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class CompanyDTO {

    @NotBlank(message = "Company name is required")
    private String name;

    @Size(min = 10, max = 13, message = "Tax code must be between 10 and 13 characters")
    private String taxCode;
}