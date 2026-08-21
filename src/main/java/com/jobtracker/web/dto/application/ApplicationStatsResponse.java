package com.jobtracker.web.dto.application;

import com.jobtracker.domain.ApplicationStatus;
import java.util.Map;

public record ApplicationStatsResponse(long total, Map<ApplicationStatus, Long> byStatus) {}
