
package com.example.clinica.service;

import com.example.clinica.dto.veterinario.*;
import com.example.clinica.entity.Veterinario;
import com.example.clinica.repository.VeterinarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VeterinarioService {

    private final VeterinarioRepository repository;

    public VeterinarioResponseDTO cadastrar(VeterinarioRequestDTO dto) {

        Veterinario veterinario = new Veterinario();
        veterinario.setNome(dto.getNome());
        veterinario.setEmail(dto.getEmail());
        veterinario.setTelefone(dto.getTelefone());
        veterinario.setCrmv(dto.getCrmv());

        Veterinario salvo = repository.save(veterinario);

        return new VeterinarioResponseDTO(
                salvo.getId(),
                salvo.getNome(),
                salvo.getEmail(),
                salvo.getTelefone(),
                salvo.getCrmv()
        );
    }

    public List<VeterinarioResponseDTO> listar() {
        return repository.findAll().stream()
                .map(v -> new VeterinarioResponseDTO(
                        v.getId(),
                        v.getNome(),
                        v.getEmail(),
                        v.getTelefone(),
                        v.getCrmv()
                )).toList();
    }
}
