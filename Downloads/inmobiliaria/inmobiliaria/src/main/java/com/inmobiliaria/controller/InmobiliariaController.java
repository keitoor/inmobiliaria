package com.inmobiliaria.controller;

import com.inmobiliaria.model.Agente;
import com.inmobiliaria.model.Inmueble;
import com.inmobiliaria.repository.AgenteRepository;
import com.inmobiliaria.repository.InmuebleRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class InmobiliariaController {

    private final AgenteRepository agenteRepo;
    private final InmuebleRepository inmuebleRepo;

    public InmobiliariaController(AgenteRepository agenteRepo, InmuebleRepository inmuebleRepo) {
        this.agenteRepo = agenteRepo;
        this.inmuebleRepo = inmuebleRepo;
    }

    @GetMapping("/")
    public String root() {
        return "redirect:/inicio";
    }

    @GetMapping("/inicio")
    public String inicio() {
        return "inicio";
    }

    @GetMapping("/listadoInmuebles")
    public String listadoInmuebles(Model model) {
        model.addAttribute("inmuebles", inmuebleRepo.findAll());
        return "listadoInmuebles";
    }

    @GetMapping("/listadoAgentes")
    public String listadoAgentes(Model model) {
        model.addAttribute("agentes", agenteRepo.findAll());
        return "listadoAgentes";
    }

    @GetMapping("/altaInmueble")
    public String altaInmuebleForm(Model model) {
        model.addAttribute("inmueble", new Inmueble());
        return "altaInmueble";
    }

    @PostMapping("/altaInmueble")
    public String altaInmueblePost(@ModelAttribute Inmueble inmueble) {
        inmuebleRepo.save(inmueble);
        return "redirect:/listadoInmuebles";
    }

    @GetMapping("/altaAgente")
    public String altaAgenteForm(Model model) {
        model.addAttribute("agente", new Agente());
        return "altaAgente";
    }

    @PostMapping("/altaAgente")
    public String altaAgentePost(@ModelAttribute Agente agente) {
        agenteRepo.save(agente);
        return "redirect:/listadoAgentes";
    }
}