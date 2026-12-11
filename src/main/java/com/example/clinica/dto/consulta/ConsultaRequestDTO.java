package com.example.clinica.dto.consulta;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
public class ConsultaRequestDTO {

    @NotNull
    private UUID animalId;

    @NotNull
    private UUID veterinarioId;

    @NotNull
    private LocalDateTime dataHora;

    private String observacoes;
}