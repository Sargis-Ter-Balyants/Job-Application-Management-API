package com.jobtracker.web.dto.user;

import com.jobtracker.domain.Role;
import java.time.Instant;
import java.util.UUID;

public record UserResponse(
        UUID id,
        String email,
        String firstName,
        String lastName,
        Role role,
        Instant createdAt
) {}
