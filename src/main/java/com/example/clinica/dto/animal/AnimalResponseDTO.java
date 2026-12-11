package com.example.clinica.dto.animal;

import lombok.*;
import java.util.UUID;

@Getter
@AllArgsConstructor
public class AnimalResponseDTO {

    private UUID id;
    private String nome;
    private UUID tutorId;
}