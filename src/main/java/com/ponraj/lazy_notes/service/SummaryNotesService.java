package com.ponraj.lazy_notes.service;

import com.ponraj.lazy_notes.dto.NotesRequestDTO;
import com.ponraj.lazy_notes.dto.NotesResponseDTO;
import com.ponraj.lazy_notes.entity.SummaryNotes;
import com.ponraj.lazy_notes.repository.SummarNotesRepository;
import com.ponraj.lazy_notes.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SummaryNotesService {
    private final SummarNotesRepository summarNotesRepository;
    private final UserRepository userRepository;

    public SummaryNotesService(SummarNotesRepository summarNotesRepository, UserRepository userRepository) {
        this.summarNotesRepository = summarNotesRepository;
        this.userRepository = userRepository;
    }

    public List<SummaryNotes> getAllNotes() {
        Long userId = getCurrentUserId();
        return summarNotesRepository.findAllByUserUserId(userId);
    }

    public SummaryNotes addNote(NotesRequestDTO requestDTO) {
//        SummaryNotes notes = dtoToEntity(requestDTO);
//        return summarNotesRepository.save(notes);
        SummaryNotes note;

        if (requestDTO.getNotesId() != null) {
            note = summarNotesRepository.findById(requestDTO.getNotesId())
                    .orElse(new SummaryNotes());
        } else {
            note = new SummaryNotes();
        }

        note.setNotes(requestDTO.getNotes());
        note.setNotesTitle(requestDTO.getTitle());
        note.setUser(userRepository.findById(getCurrentUserId()).get());

        return summarNotesRepository.save(note);
    }

    public SummaryNotes updateNote(Long id, NotesRequestDTO requestDTO) {
        if (!summarNotesRepository.existsByNotesIdAndUserUserId(id, getCurrentUserId())) {
             throw new RuntimeException("You cannot edit someone's notes");
        }
        SummaryNotes notes=summarNotesRepository.findById(id).get();
        notes.setNotesTitle(requestDTO.getTitle());
        notes.setNotes(requestDTO.getNotes());
        return summarNotesRepository.save(notes);
    }

    public HttpStatus deleteNote(Long id){
        if (!summarNotesRepository.existsByNotesIdAndUserUserId(id, getCurrentUserId())) {
            throw new RuntimeException("You cannot edit someone's notes");
        }
        summarNotesRepository.deleteById(id);
        return HttpStatus.ACCEPTED;
    }

    private Long getCurrentUserId() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        return userRepository.findUserIdByUsername(username);
    }

    private SummaryNotes dtoToEntity(NotesRequestDTO requestDTO) {
        SummaryNotes notes = new SummaryNotes();
        notes.setNotes(requestDTO.getNotes());
        notes.setNotesTitle(requestDTO.getTitle());
        notes.setUser(userRepository.findById(getCurrentUserId()).get());
        return notes;
    }

}
