package com.example.recupera;

import com.example.recupera.Entity.JugadorEntity;
import com.example.recupera.Entity.PartidaEntity;
import com.example.recupera.Entity.TiroEntity;
import com.example.recupera.Services.PartidaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/partida")
public class PartidaController {

    private final PartidaService partidaService;

    public PartidaController(PartidaService partidaService) {
        this.partidaService = partidaService;
    }

    @PostMapping("/iniciar")
    public PartidaEntity iniciarPartida(@RequestBody PartidaDTO dto) {
        return partidaService.iniciarPartida(dto);
    }

    @PostMapping("/tiro/{partidaId}")
    public TiroEntity realizarTiro(@PathVariable Long partidaId) {
        return partidaService.(partidaId);
    }

    @PutMapping("/finalizar/{partidaId}")
    public PartidaEntity finalizarPartida(@PathVariable Long partidaId) {
        return partidaService.iniciarPartida(partidaId);
    }

    @PutMapping("/recargar/{jugadorId}")
    public JugadorEntity recargarSaldo(@PathVariable Long jugadorId, @RequestParam double monto) {
        return partidaService.recargarSaldo(jugadorId, monto);
    }

    @GetMapping("/historial/{jugadorId}")
    public List<PartidaEntity> obtenerHistorialPartidas(@PathVariable Long jugadorId) {
        return partidaService;
    }

}
