
package com.example.clinica.service;

import com.example.clinica.dto.tutor.*;
import com.example.clinica.entity.Tutor;
import com.example.clinica.repository.TutorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TutorService {

    private final TutorRepository repository;

    public TutorResponseDTO cadastrar(TutorRequestDTO dto) {
        Tutor tutor = new Tutor();
        tutor.setNome(dto.getNome());
        tutor.setEmail(dto.getEmail());
        tutor.setTelefone(dto.getTelefone());
        tutor.setCpf(dto.getCpf());

        Tutor salvo = repository.save(tutor);

        return new TutorResponseDTO(
                salvo.getId(),
                salvo.getNome(),
                salvo.getEmail(),
                salvo.getTelefone(),
                salvo.getCpf()
        );
    }

    public List<TutorResponseDTO> listar() {
        return repository.findAll().stream()
                .map(t -> new TutorResponseDTO(
                        t.getId(),
                        t.getNome(),
                        t.getEmail(),
                        t.getTelefone(),
                        t.getCpf()
                )).toList();
    }
}
