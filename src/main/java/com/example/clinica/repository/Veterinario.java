package com.example.clinica.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface Veterinario extends JpaRepository<Veterinario, UUID> {
}
