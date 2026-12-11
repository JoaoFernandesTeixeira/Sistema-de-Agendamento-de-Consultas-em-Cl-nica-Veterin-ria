package com.example.clinica.dto.consulta;


import com.example.clinica.enums.StatusConsulta;
import lombok.*;
import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@AllArgsConstructor
public class ConsultaResponseDTO {

    private UUID id;
    private UUID animalId;
    private UUID veterinarioId;
    private LocalDateTime dataHora;
    private StatusConsulta status;
    private String observacoes;
}