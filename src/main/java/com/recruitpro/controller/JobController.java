package com.recruitpro.controller;

import com.recruitpro.dto.JobCreateDTO;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/jobs")
public class JobController {

    @PostMapping
    public JobCreateDTO createJob(@Valid @RequestBody JobCreateDTO dto) {

        if (dto.getSalaryMin() > dto.getSalaryMax()) {
            throw new IllegalArgumentException(
                    "Lương tối thiểu không được lớn hơn lương tối đa");
        }

        return dto;
    }
}