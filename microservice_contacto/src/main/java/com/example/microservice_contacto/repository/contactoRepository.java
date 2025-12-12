package com.example.microservice_contacto.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.microservice_contacto.model.EstadoContacto;
import com.example.microservice_contacto.model.contacto;

@Repository
public interface contactoRepository extends JpaRepository<contacto, Long> {
    
    List<contacto> findByEstado(EstadoContacto estado);
    
    List<contacto> findByEmail(String email);

    List<contacto> findByLeidoFalse();

    List<contacto> findByLeidoTrue();

    List<contacto> findByEstadoOrderByFechaEnvioDesc(EstadoContacto estado);

    Long countByEstado(EstadoContacto estado);

}