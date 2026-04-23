package com.example.recupera.Services;

import com.example.recupera.Entity.JugadorEntity;
import com.example.recupera.Entity.PartidaEntity;
import com.example.recupera.Entity.TiroEntity;
import com.example.recupera.PartidaDTO;
import com.example.recupera.Repository.JugadorRepository;
import com.example.recupera.Repository.PartidaRepositoy;
import com.example.recupera.Repository.TiroRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Random;

@Service
@RequiredArgsConstructor
public class PartidaService {

    private final JugadorRepository jugadorRepository;
    private final PartidaRepositoy partidaRepository;
    private final TiroRepository tiroRepository;
    private final Random random = new Random();

    TiroEntity tiro = new TiroEntity();


    public PartidaEntity iniciarPartida(PartidaDTO dto) {
        JugadorEntity jugador = jugadorRepository.findById(dto.getJugadorId()).orElseThrow(() -> new IllegalArgumentException(""));

        if (!jugador.isActivo())
            throw new IllegalArgumentException("Partida no encontrada");

        if (jugador.getSaldo() < dto.getApuesta())
            throw new IllegalArgumentException("");

        if ( suma == 7 || suma == 11) {

            public Partida finalizarPartida(Long partidaId) {

            }

            public JugadorEntity recargarSaldo(Long jugadorId, double monto) {
                JugadorEntity jugador = jugadorRepository.findById(jugadorId).orElseThrow(() -> new IllegalArgumentException("Jugador no encontrado"));
                jugador.setSaldo(jugador.getSaldo() + monto);
                return jugadorRepository.save(jugador);

            }
            }
    }


}



