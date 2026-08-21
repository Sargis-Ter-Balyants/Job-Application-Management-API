package com.jobtracker.web.dto.application;

import com.jobtracker.domain.ApplicationStatus;
import java.time.Instant;
import java.util.UUID;

public record StatusHistoryResponse(
        UUID id, ApplicationStatus fromStatus, ApplicationStatus toStatus, Instant changedAt) {}
