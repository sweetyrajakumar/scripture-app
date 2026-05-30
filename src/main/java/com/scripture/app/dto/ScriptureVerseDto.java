package com.scripture.app.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ScriptureVerseDto(
        Long id,

        @NotBlank @Size(max = 50)
        String book,

        @Min(1)
        Integer chapter,

        @Min(1)
        Integer verse,

        @NotBlank
        String text
) {}