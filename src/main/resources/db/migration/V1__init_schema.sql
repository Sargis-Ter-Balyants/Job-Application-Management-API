-- Job Application Management API schema

CREATE TABLE users (
    id              UUID PRIMARY KEY,
    email           VARCHAR(255) NOT NULL,
    password_hash   VARCHAR(255) NOT NULL,
    first_name      VARCHAR(100) NOT NULL,
    last_name       VARCHAR(100) NOT NULL,
    role            VARCHAR(20)  NOT NULL,
    created_at      TIMESTAMPTZ  NOT NULL,
    updated_at      TIMESTAMPTZ  NOT NULL,
    CONSTRAINT uq_users_email UNIQUE (email)
);

CREATE TABLE refresh_tokens (
    id           UUID PRIMARY KEY,
    user_id      UUID         NOT NULL REFERENCES users (id) ON DELETE CASCADE,
    token_hash   VARCHAR(64)  NOT NULL,
    expires_at   TIMESTAMPTZ  NOT NULL,
    revoked      BOOLEAN      NOT NULL DEFAULT FALSE,
    created_at   TIMESTAMPTZ  NOT NULL,
    CONSTRAINT uq_refresh_tokens_hash UNIQUE (token_hash)
);

CREATE INDEX idx_refresh_tokens_user_id ON refresh_tokens (user_id);

CREATE TABLE job_applications (
    id               UUID PRIMARY KEY,
    user_id          UUID         NOT NULL REFERENCES users (id) ON DELETE CASCADE,
    company_name     VARCHAR(200) NOT NULL,
    job_title        VARCHAR(200) NOT NULL,
    job_url          VARCHAR(2048),
    location         VARCHAR(200),
    employment_type  VARCHAR(30)  NOT NULL,
    work_mode        VARCHAR(20)  NOT NULL,
    status           VARCHAR(30)  NOT NULL,
    source           VARCHAR(100),
    salary_min       INTEGER,
    salary_max       INTEGER,
    currency         VARCHAR(3),
    applied_date     DATE,
    description      TEXT,
    created_at       TIMESTAMPTZ  NOT NULL,
    updated_at       TIMESTAMPTZ  NOT NULL,
    CONSTRAINT chk_salary_range CHECK (
        salary_min IS NULL OR salary_max IS NULL OR salary_max >= salary_min
    )
);

CREATE INDEX idx_job_applications_user_id ON job_applications (user_id);
CREATE INDEX idx_job_applications_user_status ON job_applications (user_id, status);
CREATE INDEX idx_job_applications_applied_date ON job_applications (applied_date);

CREATE TABLE application_notes (
    id              UUID PRIMARY KEY,
    application_id  UUID        NOT NULL REFERENCES job_applications (id) ON DELETE CASCADE,
    content         TEXT        NOT NULL,
    created_at      TIMESTAMPTZ NOT NULL
);

CREATE INDEX idx_application_notes_application_id ON application_notes (application_id);

CREATE TABLE application_status_history (
    id              UUID PRIMARY KEY,
    application_id  UUID        NOT NULL REFERENCES job_applications (id) ON DELETE CASCADE,
    from_status     VARCHAR(30),
    to_status       VARCHAR(30) NOT NULL,
    changed_at      TIMESTAMPTZ NOT NULL
);

CREATE INDEX idx_status_history_application_id ON application_status_history (application_id);
