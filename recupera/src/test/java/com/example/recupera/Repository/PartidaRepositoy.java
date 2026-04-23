package com.example.recupera.Repository;

import com.example.recupera.Entity.PartidaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PartidaRepositoy extends JpaRepository <PartidaEntity, Long> {
    List<PartidaEntity> findByJugadorId(Long jugadorId);
}
