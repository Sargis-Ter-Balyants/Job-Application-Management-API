package com.jobtracker.web.dto.application;

import com.jobtracker.domain.ApplicationStatus;
import com.jobtracker.domain.EmploymentType;
import com.jobtracker.domain.WorkMode;
import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;

public record ApplicationResponse(
        UUID id,
        String companyName,
        String jobTitle,
        String jobUrl,
        String location,
        EmploymentType employmentType,
        WorkMode workMode,
        ApplicationStatus status,
        String source,
        Integer salaryMin,
        Integer salaryMax,
        String currency,
        LocalDate appliedDate,
        String description,
        Instant createdAt,
        Instant updatedAt
) {}
