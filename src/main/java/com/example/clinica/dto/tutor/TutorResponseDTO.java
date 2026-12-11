package com.example.clinica.dto.tutor;

import lombok.*;
import java.util.UUID;

@Getter
@AllArgsConstructor
public class TutorResponseDTO {

    private UUID id;
    private String nome;
    private String email;
    private String telefone;
    private String cpf;
}
