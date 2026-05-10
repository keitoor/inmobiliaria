package com.inmobiliaria.model;

import com.inmobiliaria.repository.AgenteRepository;
import com.inmobiliaria.repository.InmuebleRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    private final AgenteRepository agenteRepo;
    private final InmuebleRepository inmuebleRepo;

    public DataLoader(AgenteRepository agenteRepo, InmuebleRepository inmuebleRepo) {
        this.agenteRepo = agenteRepo;
        this.inmuebleRepo = inmuebleRepo;
    }

    @Override
    public void run(String... args) throws Exception {

        if (agenteRepo.count() == 0) {
            agenteRepo.save(new Agente("Carlos", "Garcia Lopez", "COL-001", 3.5));
            agenteRepo.save(new Agente("Maria", "Martinez Ruiz", "COL-002", 4.0));
            agenteRepo.save(new Agente("Pedro", "Sanchez Gomez", "COL-003", 3.0));
            agenteRepo.save(new Agente("Ana", "Fernandez Diaz", "COL-004", 4.5));
            agenteRepo.save(new Agente("Luis", "Gonzalez Torres", "COL-005", 3.5));
            agenteRepo.save(new Agente("Elena", "Ramirez Castro", "COL-006", 5.0));
            agenteRepo.save(new Agente("Jorge", "Lopez Moreno", "COL-007", 2.5));
            agenteRepo.save(new Agente("Carmen", "Perez Jimenez", "COL-008", 4.0));
            agenteRepo.save(new Agente("Antonio", "Munoz Serrano", "COL-009", 3.0));
            agenteRepo.save(new Agente("Isabel", "Romero Navarro", "COL-010", 4.5));
        }

        if (inmuebleRepo.count() == 0) {
            inmuebleRepo.save(new Inmueble("Calle Mayor 12, Madrid", "piso", 85.0, 250000.0));
            inmuebleRepo.save(new Inmueble("Avda. Constitucion 5, Sevilla", "casa", 200.0, 380000.0));
            inmuebleRepo.save(new Inmueble("Gran Via 88, Madrid", "local", 120.0, 420000.0));
            inmuebleRepo.save(new Inmueble("Calle Sierpes 3, Sevilla", "piso", 70.0, 180000.0));
            inmuebleRepo.save(new Inmueble("Paseo Colon 14, Barcelona", "piso", 95.0, 310000.0));
            inmuebleRepo.save(new Inmueble("Calle Real 22, Valencia", "casa", 180.0, 290000.0));
            inmuebleRepo.save(new Inmueble("Avda. del Mar 7, Malaga", "local", 60.0, 150000.0));
            inmuebleRepo.save(new Inmueble("Calle Alcala 45, Madrid", "piso", 110.0, 370000.0));
            inmuebleRepo.save(new Inmueble("Plaza Espana 2, Zaragoza", "casa", 220.0, 430000.0));
            inmuebleRepo.save(new Inmueble("Calle Larios 9, Malaga", "local", 90.0, 200000.0));
        }
    }
}