package com.senai.fia.fia;

import com.senai.fia.fia.entity.Carro;
import com.senai.fia.fia.entity.Pista;
import com.senai.fia.fia.entity.TempoDeVolta;
import com.senai.fia.fia.repository.CarroRepository;
import com.senai.fia.fia.repository.PilotoRepository;
import com.senai.fia.fia.entity.Piloto;
import com.senai.fia.fia.repository.PistaRepository;
import com.senai.fia.fia.repository.TempoDeVoltaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;

@SpringBootApplication
public class FiaApplication implements CommandLineRunner {

	@Autowired
	PilotoRepository pilotoRepository;
	@Autowired
	CarroRepository carroRepository;
	@Autowired
	TempoDeVoltaRepository tempoDeVoltaRepository;
	@Autowired
	PistaRepository pistaRepository;

	 static void main(String[] args) {
		SpringApplication.run(FiaApplication.class, args);

	}

	@Override
	public void run(String... args) throws Exception {
	Piloto piloto = new Piloto();
	piloto.setNome("Kauan");
	piloto.setCarteira("FIA 2026");
	piloto.setNumero(1);
	piloto.setPontuacao(0.0);
	piloto.setIdade(10);

	pilotoRepository.save(piloto);

		Carro carro = new Carro();
		carro.setMarca("Honda");
		carro.setModelo("FIA 2026");
		carro.setAno(2006);
		carro.setWhp(0);
		carro.setPeso(10.0);
		carro.setIdentificador("001");

		carroRepository.save(carro);


        List<Piloto> pilotos = pilotoRepository.findAll();
		List<Carro> carros = carroRepository.findAll();

		for (Piloto p: pilotos) {
			System.out.print(p);
		}

		for (Carro c: carros) {
			System.out.println(c);
		}

		Pista pista = new Pista();
		pista.setMetros(3);
		pista.setNome("Pista Fodinha");
		pista.setPais("Alemanha");
		pista.setTipo("Circuito");

		pistaRepository.save(pista);

		TempoDeVolta tempoDeVolta = new TempoDeVolta();

		tempoDeVolta.setCarro(carro);
		tempoDeVolta.setMinuto(5);
		tempoDeVolta.setSegundo(14);
		tempoDeVolta.setMilesimo(10);
		tempoDeVolta.setPista(pista);
		tempoDeVolta.setPiloto(piloto);

		tempoDeVoltaRepository.save(tempoDeVolta);






	}
}
