package com.ponraj.lazy_notes.controller;

import com.ponraj.lazy_notes.dto.NotesRequestDTO;
import com.ponraj.lazy_notes.entity.SummaryNotes;
import com.ponraj.lazy_notes.service.SummaryNotesService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/lazy-notes")
public class SummaryNotesController {
    private final SummaryNotesService summaryNotesService;

    public SummaryNotesController(SummaryNotesService summaryNotesService) {
        this.summaryNotesService = summaryNotesService;
    }

    @GetMapping("/all-notes")
    public ResponseEntity<List<SummaryNotes>> getAllNotes(){
        return new ResponseEntity<>(summaryNotesService.getAllNotes(),HttpStatus.OK);
    }
    @PostMapping("/add-note")
    public ResponseEntity<SummaryNotes> addNote(@RequestBody NotesRequestDTO requestDTO){
        System.err.println(requestDTO);
        return new ResponseEntity<>(summaryNotesService.addNote(requestDTO),HttpStatus.OK);
    }
    @PutMapping("/update-note/{id}")
    public ResponseEntity<SummaryNotes> updateNote(@RequestBody @Valid NotesRequestDTO requestDTO, @PathVariable Long id){
        return new ResponseEntity<>(summaryNotesService.updateNote(id,requestDTO),HttpStatus.OK);
    }
    @DeleteMapping("/delete-note/{id}")
    public ResponseEntity<HttpStatus> deleteNote(@PathVariable Long id){
        return new ResponseEntity<>(summaryNotesService.deleteNote(id));
    }
}
