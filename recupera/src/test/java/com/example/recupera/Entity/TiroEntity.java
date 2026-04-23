package com.example.recupera.Entity;

import jakarta.persistence.*;
import lombok.*;

@Data
@Entity
@Table(name = "Tiro")
@AllArgsConstructor
@NoArgsConstructor
public class TiroEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "id_partida")
    private PartidaEntity partida;

    private int dado1;
    private int dado2;
    private int suma;
    private boolean ganador;
}

