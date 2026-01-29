package com.example.Persona_Finance_Tracker.dto;



import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class EntryRequestDto {

    @NotNull
    private Double amount;

    @NotBlank
    private String category;

    private String description;

    @NotNull
    private LocalDate date;

    @NotNull
    private String type; // INCOME or EXPENSE
}

