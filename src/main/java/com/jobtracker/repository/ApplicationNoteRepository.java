package com.jobtracker.repository;

import com.jobtracker.domain.ApplicationNote;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ApplicationNoteRepository extends JpaRepository<ApplicationNote, UUID> {

    List<ApplicationNote> findByApplicationIdOrderByCreatedAtDesc(UUID applicationId);

    Optional<ApplicationNote> findByIdAndApplicationId(UUID id, UUID applicationId);
}
