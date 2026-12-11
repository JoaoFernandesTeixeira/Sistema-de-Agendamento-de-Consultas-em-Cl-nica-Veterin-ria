package com.example.clinica.dto.veterinario;

import lombok.*;
import java.util.UUID;

@Getter
@AllArgsConstructor
public class VeterinarioResponseDTO {

    private UUID id;
    private String nome;
    private String email;
    private String telefone;
    private String crmv;
}
