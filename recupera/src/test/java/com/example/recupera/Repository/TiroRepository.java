package com.example.recupera.Repository;

import com.example.recupera.Entity.TiroEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TiroRepository extends JpaRepository<TiroEntity,Long> {

}
