package com.example.microservice_gestionproducto.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "productos")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 25)
    public String nombre;

    @Column(nullable = false, length = 25)
    public String tipo;

    @Column(nullable = false, length = 5)
    public String stock;

    @Column(nullable = false, length = 100)
    public String descripcion;

    @Column(nullable = false)
    public Double precio;

    @Column(length = 255)
    public String imagenUrl;


}
