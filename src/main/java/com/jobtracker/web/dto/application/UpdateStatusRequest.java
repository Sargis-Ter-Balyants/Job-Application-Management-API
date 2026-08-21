package com.jobtracker.web.dto.application;

import com.jobtracker.domain.ApplicationStatus;
import jakarta.validation.constraints.NotNull;

public record UpdateStatusRequest(@NotNull ApplicationStatus status) {}
