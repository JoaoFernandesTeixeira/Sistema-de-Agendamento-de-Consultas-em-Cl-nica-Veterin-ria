package com.example.clinica.dto.animal;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;
import java.util.UUID;

@Getter
@Setter
public class AnimalRequestDTO {

    @NotBlank
    private String nome;

    @NotNull
    private UUID tutorId;
}
