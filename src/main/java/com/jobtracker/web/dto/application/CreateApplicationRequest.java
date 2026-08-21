package com.jobtracker.web.dto.application;

import com.jobtracker.domain.ApplicationStatus;
import com.jobtracker.domain.EmploymentType;
import com.jobtracker.domain.WorkMode;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;

public record CreateApplicationRequest(
        @NotBlank @Size(max = 200) String companyName,
        @NotBlank @Size(max = 200) String jobTitle,
        @Size(max = 2048) String jobUrl,
        @Size(max = 200) String location,
        @NotNull EmploymentType employmentType,
        @NotNull WorkMode workMode,
        ApplicationStatus status,
        @Size(max = 100) String source,
        @Min(0) Integer salaryMin,
        @Min(0) Integer salaryMax,
        @Size(min = 3, max = 3) String currency,
        LocalDate appliedDate,
        String description
) {}
