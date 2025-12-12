package com.example.microservice_gestionproducto.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.microservice_gestionproducto.model.producto;

@Repository
public interface productoRepository extends JpaRepository<producto, Long> {

  

}
