package com.senai.fia.fia.repository;

import com.senai.fia.fia.entity.Piloto;
import com.senai.fia.fia.entity.TempoDeVolta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TempoDeVoltaRepository
        extends JpaRepository<TempoDeVolta, Integer> {


}
