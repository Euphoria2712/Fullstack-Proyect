package com.example.microservice_contacto.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.GenerationType;

@Entity
@Table(name = "contacto")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class contacto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nombre", nullable = false)
    private String nombre;

    @Column(name = "email", nullable = false)
    private String email;

    @Column(name = "telefono", nullable = false)
    private String telefono;

    @Column(name = "mensaje",nullable = false, columnDefinition = "TEXT")
    private String mensaje;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private EstadoContacto estado;        

    @Column
    private LocalDateTime fechaEnvio;

    @Column
    private LocalDateTime fechaSolucion;

    @Column(columnDefinition = "TEXT")
    private String respuesta;
    
    @Column(nullable = false)
    private boolean leido;

    public contacto(String nombre, String email, String telefono, String mensaje) {
        this.nombre = nombre;
        this.email = email;
        this.telefono = telefono;
        this.mensaje = mensaje;
        this.estado = EstadoContacto.EN_PROCESO;
        this.fechaEnvio = LocalDateTime.now();
        this.leido = false;
    }
}
