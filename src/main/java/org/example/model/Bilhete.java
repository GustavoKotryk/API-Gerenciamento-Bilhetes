package org.example.model;

import jakarta.persistence.*;
import lombok.Data;

@Data

@Entity
public class Bilhete {

    @Id

    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;
    private String assunto;

    @Enumerated(EnumType.STRING)
    private Prioridade prioridade;

    @Enumerated(EnumType.STRING)
    private Status status;
}