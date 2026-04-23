package com.example.recupera.Entity;

import com.example.recupera.EstadoJuego;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@Table(name = "Partida")
@AllArgsConstructor
@NoArgsConstructor
public class PartidaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;
    private int fecha;

    @Enumerated (EnumType.STRING)
    private EstadoJuego estado;

    @ManyToOne
    @JoinColumn (name = "id_partida")
    private JugadorEntity jugador;
}
