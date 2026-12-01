package com.senai.fia.fia.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table
@Entity(name = "piloto")

public class Piloto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column
    private Integer idade;

    @Column(nullable = false, unique = true)
    private Integer numero;

    @Column
    private Double pontuacao;

    @Column(nullable = false)
    private String carteira;

    @Column(nullable = false)
    private String nome;


}
