package com.ponraj.lazy_notes.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Data
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;
    @Column(unique = true)
    private String username;
    private String password;

    @OneToMany(cascade = CascadeType.REMOVE, mappedBy = "user")
    private List<SummaryNotes> notesList;
}
