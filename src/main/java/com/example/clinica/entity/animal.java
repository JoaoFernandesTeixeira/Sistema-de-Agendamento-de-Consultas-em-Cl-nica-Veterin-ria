package com.example.clinica.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class animal {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)

    private Long id;

    private String nome;

    @ManyToOne
    private Tutor tutor;
}
