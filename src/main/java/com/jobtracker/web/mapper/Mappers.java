package com.jobtracker.web.mapper;

import com.jobtracker.domain.ApplicationNote;
import com.jobtracker.domain.JobApplication;
import com.jobtracker.domain.StatusHistory;
import com.jobtracker.domain.User;
import com.jobtracker.web.dto.application.ApplicationResponse;
import com.jobtracker.web.dto.application.NoteResponse;
import com.jobtracker.web.dto.application.StatusHistoryResponse;
import com.jobtracker.web.dto.user.UserResponse;

public final class Mappers {

    private Mappers() {}

    public static UserResponse toUserResponse(User user) {
        return new UserResponse(
                user.getId(),
                user.getEmail(),
                user.getFirstName(),
                user.getLastName(),
                user.getRole(),
                user.getCreatedAt());
    }

    public static ApplicationResponse toApplicationResponse(JobApplication application) {
        return new ApplicationResponse(
                application.getId(),
                application.getCompanyName(),
                application.getJobTitle(),
                application.getJobUrl(),
                application.getLocation(),
                application.getEmploymentType(),
                application.getWorkMode(),
                application.getStatus(),
                application.getSource(),
                application.getSalaryMin(),
                application.getSalaryMax(),
                application.getCurrency(),
                application.getAppliedDate(),
                application.getDescription(),
                application.getCreatedAt(),
                application.getUpdatedAt());
    }

    public static NoteResponse toNoteResponse(ApplicationNote note) {
        return new NoteResponse(note.getId(), note.getContent(), note.getCreatedAt());
    }

    public static StatusHistoryResponse toHistoryResponse(StatusHistory history) {
        return new StatusHistoryResponse(
                history.getId(), history.getFromStatus(), history.getToStatus(), history.getChangedAt());
    }
}
