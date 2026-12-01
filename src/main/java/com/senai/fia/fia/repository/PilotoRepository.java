package com.senai.fia.fia.repository;

import com.senai.fia.fia.entity.Piloto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PilotoRepository
        extends JpaRepository<Piloto, Integer> {


}
