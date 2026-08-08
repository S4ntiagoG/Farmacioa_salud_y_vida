package com.farmacia.saludyvida.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.farmacia.saludyvida.model.Medicamento;

@Repository
public interface MedicamentoRepository extends JpaRepository<Medicamento, Long> 
{
    // No requiere escribir métodos  para operaciones  de CRUD.
}