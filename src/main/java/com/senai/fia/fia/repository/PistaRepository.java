package com.senai.fia.fia.repository;

import com.senai.fia.fia.entity.Piloto;
import com.senai.fia.fia.entity.Pista;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PistaRepository
        extends JpaRepository<Pista, Integer> {


}
