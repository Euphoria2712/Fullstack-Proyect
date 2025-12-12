package com.example.microservice_gestionproducto.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.microservice_gestionproducto.model.producto;
import com.example.microservice_gestionproducto.repository.productoRepository;

@Service
public class productoService {

    @Autowired
    private productoRepository ProductoRepository;

    public List<producto> obtenerProductos(){
        return ProductoRepository.findAll();
        
    }

    public producto buscaProductoPorId(Long id) {
        return ProductoRepository.findById(id).orElseThrow(()-> new RuntimeException("Producto no encontado "));
    }

    public producto crearProducto(producto Producto) {
        return ProductoRepository.save(Producto);
    }

    public producto actualizarProductod(Long id, producto ProductoActualizado) {
        producto productoExistente = ProductoRepository.findById(id).orElseThrow(() -> new RuntimeException("Producto no encontrado"));
        productoExistente.setNombre(ProductoActualizado.getNombre());
        productoExistente.setTipo(ProductoActualizado.getTipo());
        productoExistente.setStock(ProductoActualizado.getStock());
        productoExistente.setDescripcion(ProductoActualizado.getDescripcion());
        productoExistente.setPrecio(ProductoActualizado.getPrecio());
        productoExistente.setImagenUrl(ProductoActualizado.getImagenUrl());
        return ProductoRepository.save(productoExistente);
    }

    public producto eliminarProducto(Long id) {
        producto productoExistente = ProductoRepository.findById(id).orElseThrow(() -> new RuntimeException("Producto no encontrado"));
        ProductoRepository.delete(productoExistente);
        return productoExistente;
    }
}
