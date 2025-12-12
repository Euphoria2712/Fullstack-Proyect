package com.example.microservice_venta.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.microservice_venta.model.venta;
import com.example.microservice_venta.service.ventaService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;

@RequestMapping("/ventas")
@RestController
@CrossOrigin(origins = "*")
@Tag(name = "Venta Controller", description = "Operaciones relacionadas con la gestión de ventas")
public class ventaController {

    @Autowired
    private ventaService ventaService;

    @Operation(summary = "Obtener todas las ventas",
        description = "Devuelve una lista de todas las ventas registradas en el sistema."
    )

    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Ventas obtenidas exitosamente"),
        @ApiResponse(responseCode = "404", description = "No se encontraron ventas")
    })

    @GetMapping
    public ResponseEntity<List<venta>> obtenerTodasLasVentas() {
        List<venta> ventas = ventaService.obtenerTodaLasVentas();
        return ResponseEntity.ok(ventas);

    }

    @Operation(summary = "Obtener venta por ID",
        description = "Devuelve una venta específica por su ID."
    )

    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Venta encontrada"),
        @ApiResponse(responseCode = "404", description = "Venta no encontrada")
    })

    @GetMapping("/{id}")
    public ResponseEntity<venta> obtenerVentaPorId(@PathVariable Long id) {
        try {
            venta venta = ventaService.obtenerVentaPorId(id);
            return ResponseEntity.ok(venta);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @Operation(summary = "Crear una nueva venta",
        description = "Permite crear una nueva venta en el sistema."
    )

    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Venta creada exitosamente"),
        @ApiResponse(responseCode = "400", description = "Solicitud inválida")
    })

    @PostMapping
    public ResponseEntity<venta> crearVenta(@RequestBody venta nuevaVenta) {
        try {
            venta ventaCreada = ventaService.crearVenta(nuevaVenta);
            return ResponseEntity.status(HttpStatus.CREATED).body(ventaCreada);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @Operation(summary = "Actualizar una venta",
        description = "Permite actualizar los detalles de una venta existente."
    )

    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Venta actualizada exitosamente"),
        @ApiResponse(responseCode = "404", description = "Venta no encontrada"),
        @ApiResponse(responseCode = "400", description = "Solicitud inválida")
    })

    @PutMapping("/{id}")
    public ResponseEntity<venta> actualizarVenta(@PathVariable Long id, @RequestBody venta ventaActualizada) {
        try {
            venta venta = ventaService.actualizarVenta(id, ventaActualizada);
            return ResponseEntity.ok(venta);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @Operation(summary = "Eliminar una venta",
        description = "Permite eliminar una venta del sistema por su ID."
    )
    
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "Venta eliminada exitosamente"),
        @ApiResponse(responseCode = "404", description = "Venta no encontrada")
    })

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarVenta(@PathVariable Long id) {
        try {
            ventaService.eliminarVenta(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @Operation(summary = "Obtener ventas por usuario ID",
        description = "Devuelve una lista de ventas asociadas a un usuario específico por su ID."
    )

    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Ventas obtenidas exitosamente"),
        @ApiResponse(responseCode = "404", description = "No se encontraron ventas para el usuario")
    })

    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<List<venta>> obtenerVentasPorUsuarioId(@PathVariable Long usuarioId) {
        List<venta> ventas = ventaService.obtenerVentasPorUsuarioId(usuarioId);
        return ResponseEntity.ok(ventas);
    }

    @Operation(summary = "Obtener ventas por producto ID",
        description = "Devuelve una lista de ventas asociadas a un producto específico por su ID."
    )

    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Ventas obtenidas exitosamente"),
        @ApiResponse(responseCode = "404", description = "No se encontraron ventas para el producto")
    })

    @GetMapping("/producto/{productoId}")
    public ResponseEntity<List<venta>> obtenerVentasPorProductoId(@PathVariable Long productoId) {
        List<venta> ventas = ventaService.obtenerVentasPorProductoId(productoId);
        return ResponseEntity.ok(ventas);
    }

    @Operation(summary = "Calcular total de ventas",
        description = "Calcula el total de todas las ventas registradas en el sistema."
    )

    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Total de ventas calculado exitosamente"),
        @ApiResponse(responseCode = "500", description = "Error al calcular el total de ventas")
    })

    @GetMapping("/totalVentas")
    public ResponseEntity<Double> calcularTotalVentas() {
        double totalVentas = ventaService.calcularTotalVentas();
        return ResponseEntity.ok(totalVentas);
    }

    @Operation(summary = "Contar total de ventas",
        description = "Devuelve el número total de ventas registradas en el sistema."
    )   
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Cantidad de ventas obtenida exitosamente"),
        @ApiResponse(responseCode = "500", description = "Error al contar las ventas")
    })

    @GetMapping("/contarVentas")
    public ResponseEntity<Long> contarVentas() {
        long cantidadVentas = ventaService.contarVentas();
        return ResponseEntity.ok(cantidadVentas);
    }

}
