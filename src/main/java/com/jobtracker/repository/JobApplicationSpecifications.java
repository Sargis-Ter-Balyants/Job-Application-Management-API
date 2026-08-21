package com.jobtracker.repository;

import com.jobtracker.domain.ApplicationStatus;
import com.jobtracker.domain.EmploymentType;
import com.jobtracker.domain.JobApplication;
import com.jobtracker.domain.WorkMode;
import java.time.LocalDate;
import java.util.UUID;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.util.StringUtils;

public final class JobApplicationSpecifications {

    private JobApplicationSpecifications() {}

    public static Specification<JobApplication> belongsTo(UUID userId) {
        return (root, query, cb) -> cb.equal(root.get("user").get("id"), userId);
    }

    public static Specification<JobApplication> hasStatus(ApplicationStatus status) {
        return status == null ? null : (root, query, cb) -> cb.equal(root.get("status"), status);
    }

    public static Specification<JobApplication> hasEmploymentType(EmploymentType type) {
        return type == null ? null : (root, query, cb) -> cb.equal(root.get("employmentType"), type);
    }

    public static Specification<JobApplication> hasWorkMode(WorkMode mode) {
        return mode == null ? null : (root, query, cb) -> cb.equal(root.get("workMode"), mode);
    }

    public static Specification<JobApplication> companyContains(String company) {
        if (!StringUtils.hasText(company)) {
            return null;
        }
        String pattern = "%" + company.toLowerCase() + "%";
        return (root, query, cb) -> cb.like(cb.lower(root.get("companyName")), pattern);
    }

    public static Specification<JobApplication> titleContains(String title) {
        if (!StringUtils.hasText(title)) {
            return null;
        }
        String pattern = "%" + title.toLowerCase() + "%";
        return (root, query, cb) -> cb.like(cb.lower(root.get("jobTitle")), pattern);
    }

    public static Specification<JobApplication> appliedFrom(LocalDate from) {
        return from == null
                ? null
                : (root, query, cb) -> cb.greaterThanOrEqualTo(root.get("appliedDate"), from);
    }

    public static Specification<JobApplication> appliedTo(LocalDate to) {
        return to == null
                ? null
                : (root, query, cb) -> cb.lessThanOrEqualTo(root.get("appliedDate"), to);
    }
}
