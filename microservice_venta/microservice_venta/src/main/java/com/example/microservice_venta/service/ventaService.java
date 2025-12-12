package com.example.microservice_venta.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.microservice_venta.repository.ventaRepository;
import com.example.microservice_venta.model.venta;

@Service
public class ventaService {

    @Autowired
    private ventaRepository ventaRepository;

    public List<venta> obtenerTodaLasVentas() {
        return ventaRepository.findAll();
    }

    public venta obtenerVentaPorId(Long id) {
        return ventaRepository.findById(id).orElseThrow(()-> new RuntimeException("Venta no encontrada con id: " + id));
    }

    public venta crearVenta(venta nuevaVenta) {
        if (nuevaVenta.getCantidad() <= 0) {
            throw new RuntimeException("La cantidad debe ser mayor que cero.");
        }
        if (nuevaVenta.getPrecioTotal() <= 0) {
            throw new RuntimeException("El precio total debe ser mayor que cero.");
        }
        return ventaRepository.save(nuevaVenta);
    }

    public venta actualizarVenta(Long id, venta ventaActualizada) {
        venta ventaExistente = obtenerVentaPorId(id);
        ventaExistente.setProductoId(ventaActualizada.getProductoId());
        ventaExistente.setClienteId(ventaActualizada.getClienteId());
        ventaExistente.setCantidad(ventaActualizada.getCantidad());
        ventaExistente.setPrecioTotal(ventaActualizada.getPrecioTotal());
        ventaExistente.setFechaVenta(ventaActualizada.getFechaVenta());
        return ventaRepository.save(ventaExistente);
    }

    public void eliminarVenta(Long id) {
        ventaRepository.deleteById(id);
    }

    public List<venta> obtenerVentasPorUsuarioId(Long usuarioId) {
        return ventaRepository.findByClienteId(usuarioId);
    }

    public List<venta> obtenerVentasPorProductoId(Long productoId) {
        return ventaRepository.findByProductoId(productoId);
    }

    public double calcularTotalVentas() {
        List<venta> ventas = ventaRepository.findAll();
        return ventas.stream().mapToDouble(venta::getPrecioTotal).sum();
    }
    
    public long contarVentas() {
        return ventaRepository.count();
    }
}
