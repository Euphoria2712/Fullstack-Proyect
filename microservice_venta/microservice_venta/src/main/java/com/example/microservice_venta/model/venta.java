package com.example.microservice_venta.model;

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
@Table(name = "venta")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class venta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "productoId", nullable = false)
    private Long productoId;

    @Column(name = "clienteId", nullable = false)
    private Long clienteId;

    @Column(name = "cantidad", nullable = false)
    private Integer cantidad;

    @Column(name = "precioTotal", nullable = false)
    private Double precioTotal;

    @Column(name = "fechaVenta", nullable = false)
    private String fechaVenta;

}
