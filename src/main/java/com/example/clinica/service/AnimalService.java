
package com.example.clinica.service;

import com.example.clinica.dto.animal.*;
import com.example.clinica.entity.Animal;
import com.example.clinica.repository.AnimalRepository;
import com.example.clinica.repository.TutorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AnimalService {

    private final AnimalRepository animalRepository;
    private final TutorRepository tutorRepository;

    public AnimalResponseDTO cadastrar(AnimalRequestDTO dto) {

        var tutor = tutorRepository.findById(dto.getTutorId())
                .orElseThrow(() -> new RuntimeException("Tutor não encontrado"));

        Animal animal = new Animal();
        animal.setNome(dto.getNome());
        animal.setTutor(tutor);

        Animal salvo = animalRepository.save(animal);

        return new AnimalResponseDTO(
                salvo.getId(),
                salvo.getNome(),
                tutor.getId()
        );
    }

    public List<AnimalResponseDTO> listarPorTutor(UUID tutorId) {
        return animalRepository.findAll().stream()
                .filter(a -> a.getTutor().getId().equals(tutorId))
                .map(a -> new AnimalResponseDTO(
                        a.getId(),
                        a.getNome(),
                        a.getTutor().getId()
                )).toList();
    }
}
