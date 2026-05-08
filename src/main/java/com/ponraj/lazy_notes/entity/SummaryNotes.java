package com.ponraj.lazy_notes.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "summary_notes")
public class SummaryNotes {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long notesId;
    @Lob
    private String notes;

    private String notesTitle;

    @ManyToOne
    @JoinColumn(name = "user_id")
    @JsonIgnore
    private User user;
}
