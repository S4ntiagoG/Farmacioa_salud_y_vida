package com.farmacia.saludyvida.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.farmacia.saludyvida.model.Medicamento;
import com.farmacia.saludyvida.repository.MedicamentoRepository;

@Service
public class MedicamentoService {

    private final MedicamentoRepository medicamentoRepository;

    // Inyección de dependencias por constructor
    public MedicamentoService(MedicamentoRepository medicamentoRepository) {
        this.medicamentoRepository = medicamentoRepository;
    }

    // Listar todos los medicamentos
    public List<Medicamento> obtenerTodos() {
        return medicamentoRepository.findAll();
    }

    // Guardar medicamento aplicando validaciones
    public Medicamento guardarMedicamento(Medicamento medicamento) {
        if (medicamento.getPrecio() <= 0) {
            throw new IllegalArgumentException("El precio del medicamento debe ser mayor a cero.");
        }
        if (medicamento.getCantidadInventario() <= 0) {
            throw new IllegalArgumentException("La cantidad en inventario no puede ser cero o negativa.");
        }
        // verificar que el nombre no sea nulo o vacío (adicional )
        if (medicamento.getNombre() == null || medicamento.getNombre().trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del medicamento no puede estar vacío.");
        }

        return medicamentoRepository.save(medicamento);
    }
}
