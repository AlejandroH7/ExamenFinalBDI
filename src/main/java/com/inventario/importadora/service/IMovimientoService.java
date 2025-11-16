package com.inventario.importadora.service;

import com.inventario.importadora.entity.Movimiento;

import java.util.List;
import java.util.Optional;

public interface IMovimientoService {
    List<Movimiento> findAll();
    Optional<Movimiento> findById(Long id);
    Movimiento registrarMovimiento(Movimiento movimiento);
}
