package com.example.microservice_venta.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.microservice_venta.model.venta;

@Repository
public interface ventaRepository extends JpaRepository<venta, Long> {
    
    List<venta> findByClienteId(Long clienteId);

    List<venta> findByProductoId(Long productoId);

}
