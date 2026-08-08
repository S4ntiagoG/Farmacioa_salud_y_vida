package com.farmacia.saludyvida.controller;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.farmacia.saludyvida.model.Medicamento;
import com.farmacia.saludyvida.service.MedicamentoService;

@RestController
@RequestMapping("/api/medicamentos")
public class MedicamentoController {

    private final MedicamentoService medicamentoService;

    public MedicamentoController(MedicamentoService medicamentoService) 
    {
        this.medicamentoService = medicamentoService;
    }

    // Endpoint GET para listar todos los medicamentos (Devuelve HTTP 200 OK)
    @GetMapping
    public List<Medicamento> obtenerTodos() 
    {
        return medicamentoService.obtenerTodos();
    }

    // Endpoint POST para registrar un nuevo medicamento (Devuelve HTTP 201 CREATED)
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Medicamento crearMedicamento(@RequestBody Medicamento medicamento) 
    {
        return medicamentoService.guardarMedicamento(medicamento);
    }
}
