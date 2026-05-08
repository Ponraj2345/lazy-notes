package com.ponraj.lazy_notes.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.ToString;

@Data
@ToString
public class NotesRequestDTO {
    private Long notesId;
    @NotBlank(message = "Notes must have some content")
    private String notes;
    @NotBlank(message = "notes must have a title")
    private String title;
}
