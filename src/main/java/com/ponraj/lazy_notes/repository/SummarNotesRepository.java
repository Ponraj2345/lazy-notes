package com.ponraj.lazy_notes.repository;

import com.ponraj.lazy_notes.entity.SummaryNotes;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SummarNotesRepository extends JpaRepository<SummaryNotes,Long> {
    List<SummaryNotes> findAllByUserUserId(Long userId);
    boolean existsByNotesIdAndUserUserId(Long notesId, Long userId);
}
