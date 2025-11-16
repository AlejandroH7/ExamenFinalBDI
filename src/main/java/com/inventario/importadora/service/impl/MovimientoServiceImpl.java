package com.inventario.importadora.service.impl;

import com.inventario.importadora.entity.Movimiento;
import com.inventario.importadora.entity.Producto;
import com.inventario.importadora.repository.MovimientoRepository;
import com.inventario.importadora.repository.ProductoRepository;
import com.inventario.importadora.service.IMovimientoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class MovimientoServiceImpl implements IMovimientoService {

    private final MovimientoRepository movimientoRepository;
    private final ProductoRepository productoRepository;

    @Override
    public List<Movimiento> findAll() {
        return movimientoRepository.findAll();
    }

    @Override
    public Optional<Movimiento> findById(Long id) {
        return movimientoRepository.findById(id);
    }

    @Override
    @Transactional
    public Movimiento registrarMovimiento(Movimiento movimiento) {
        Long idProducto = movimiento.getProducto().getId_producto();
        Producto producto = productoRepository.findById(idProducto)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

        if ("ENTRADA".equals(movimiento.getTipo_movimiento())) {
            int nuevoStock = producto.getCantidad_stock() + movimiento.getCantidad();
            producto.setCantidad_stock(nuevoStock);
        } else if ("SALIDA".equals(movimiento.getTipo_movimiento())) {
            if (producto.getCantidad_stock() < movimiento.getCantidad()) {
                throw new RuntimeException("Stock insuficiente");
            }
            int nuevoStock = producto.getCantidad_stock() - movimiento.getCantidad();
            producto.setCantidad_stock(nuevoStock);
        } else {
            throw new RuntimeException("Tipo de movimiento no válido");
        }

        movimiento.setFecha(LocalDateTime.now());
        productoRepository.save(producto);
        return movimientoRepository.save(movimiento);
    }
}
