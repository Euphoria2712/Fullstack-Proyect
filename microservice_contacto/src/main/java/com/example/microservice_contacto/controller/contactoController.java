package com.example.microservice_contacto.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.microservice_contacto.model.contacto;
import com.example.microservice_contacto.service.contactoService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

@RestController
@RequestMapping("/contactos")
@CrossOrigin(origins = "*")
@Tag(name = "Gestión de Contactos", description = "Operaciones relacionadas con la gestión de contactos")
public class contactoController {

    @Autowired
    private contactoService contactoService;

    @Operation(summary = "Obtener todos los contactos", description = "Devuelve una lista de todos los contactos.")

    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Lista de contactos obtenida correctamente"),
        @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })

    @GetMapping
    public ResponseEntity<List<contacto>> obtenerTodosLosContactos() {
        List<contacto> contactos = contactoService.obtenerTodosLosContactos();
        return ResponseEntity.ok(contactos);
    }

    @Operation(summary = "Obtener contacto por ID", description = "Devuelve un contacto específico según su ID.")

    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Contacto obtenido correctamente"),
        @ApiResponse(responseCode = "404", description = "Contacto no encontrado"),
        @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })

    @GetMapping("/{id}")
    public ResponseEntity<contacto> obtenerContactoPorId(@PathVariable Long id) {
        try {
            contacto contacto = contactoService.obtenerContactoPorId(id);
            return ResponseEntity.ok(contacto);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @Operation(summary = "Actualizar contacto", description = "Actualiza los datos de un contacto existente.")

    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Contacto actualizado correctamente"),
        @ApiResponse(responseCode = "404", description = "Contacto no encontrado"),
        @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })

    @PostMapping("/{id}")
    public ResponseEntity<contacto> actualizarContacto(@PathVariable Long id,
            @RequestBody contacto contactoActualizado) {
        try {
            contacto contacto = contactoService.actualizarContacto(id, contactoActualizado);
            return ResponseEntity.ok(contacto);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @Operation(summary = "Eliminar contacto", description = "Elimina un contacto existente según su ID.")

    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "Contacto eliminado correctamente"),
        @ApiResponse(responseCode = "404", description = "Contacto no encontrado"),
        @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarContacto(@PathVariable Long id) {
        try {
            contactoService.eliminarContacto(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @Operation(summary = "Marcar contacto como leído", description = "Marca un contacto como leído según su ID.")

    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Contacto marcado como leído correctamente"),
        @ApiResponse(responseCode = "404", description = "Contacto no encontrado"),
        @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })

    @PatchMapping("/{id}/marcar-leido")
    public ResponseEntity<contacto> marcarContactoComoLeido(@PathVariable Long id) {
        try {
            contacto contactoExistente = contactoService.marcarComoLeido(id);
            return ResponseEntity.ok(contactoExistente);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @Operation(summary = "Marcar contacto como no leído", description = "Marca un contacto como no leído según su ID.")

    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Contacto marcado como no leído correctamente"),
        @ApiResponse(responseCode = "404", description = "Contacto no encontrado"),
        @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })

    @PatchMapping("/{id}/marcar-no-leido")
    public ResponseEntity<contacto> marcarContactoComoNoLeido(@PathVariable Long id) {
        try {
            contacto contactoExistente = contactoService.marcarComoNoLeido(id);
            return ResponseEntity.ok(contactoExistente);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @Operation(summary = "Marcar contacto como solucionado", description = "Marca un contacto como solucionado según su ID.")

    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Contacto marcado como solucionado correctamente"),
        @ApiResponse(responseCode = "404", description = "Contacto no encontrado"),
        @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })

    @PatchMapping("/{id}/marcar-solucionado")
    public ResponseEntity<contacto> marcarComoSolucionado(@PathVariable Long id,
            @RequestBody Map<String, String> body) {
        try {
            String respuesta = body.get("respuesta");
            contacto contactoExistente = contactoService.marcarComoSolucionado(id, respuesta);
            return ResponseEntity.ok(contactoExistente);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @Operation(summary = "Marcar contacto como en proceso", description = "Marca un contacto como en proceso según su ID.")

    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Contacto marcado como en proceso correctamente"),
        @ApiResponse(responseCode = "404", description = "Contacto no encontrado"),
        @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })

    @PatchMapping("/{id}/marcar-en-proceso")
    public ResponseEntity<contacto> marcarComoEnProceso(@PathVariable Long id) {
        try {
            contacto contactoExistente = contactoService.marcarComoEnProceso(id);
            return ResponseEntity.ok(contactoExistente);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @Operation(summary = "Obtener contactos en proceso", description = "Devuelve una lista de contactos que están en proceso.")

    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Lista de contactos en proceso obtenida correctamente"),
        @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })

    @GetMapping("/en-proceso")
    public ResponseEntity<List<contacto>> obtenerContactosEnProceso() {
        List<contacto> contactos = contactoService.obtenerContactoEnProceso();
        return ResponseEntity.ok(contactos);
    }

    @Operation(summary = "Obtener contactos solucionados", description = "Devuelve una lista de contactos que han sido solucionados.")

    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Lista de contactos solucionados obtenida correctamente"),
        @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })

    @GetMapping("/solucionado")
    public ResponseEntity<List<contacto>> obtenerContactoSolucionados() {
        List<contacto> contactos = contactoService.obtenerContactoSolucionados();
        return ResponseEntity.ok(contactos);
    }

    @Operation(summary = "Obtener contactos por email", description = "Devuelve una lista de contactos que coinciden con el email proporcionado.")

    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Lista de contactos obtenida correctamente"),
        @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })

    @GetMapping("/email/{email}")
    public ResponseEntity<List<contacto>> obtenerContactosPorEmail(@PathVariable String email) {
        List<contacto> contactos = contactoService.obtenerContactoPorEmail(email);
        return ResponseEntity.ok(contactos);
    }

    @Operation(summary = "Obtener contactos no leídos", description = "Devuelve una lista de contactos que no han sido leídos.")

    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Lista de contactos no leídos obtenida correctamente"),
        @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })

    @GetMapping("/no-leidos")
    public ResponseEntity<List<contacto>> obtenerContactosNoLeidos() {
        List<contacto> contactos = contactoService.obtenerContactosNoLeidos();
        return ResponseEntity.ok(contactos);
    }

    @Operation(summary = "Obtener contactos leídos", description = "Devuelve una lista de contactos que han sido leídos.")

    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Lista de contactos leídos obtenida correctamente"),
        @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })

    @GetMapping("/leidos")
    public ResponseEntity<List<contacto>> obtenerContactosLeidos() {
        List<contacto> contactos = contactoService.obtenerContactosLeidos();
        return ResponseEntity.ok(contactos);
    }

    @Operation(summary = "Responder contacto", description = "Agrega una respuesta a un contacto existente.")

    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Contacto respondido correctamente"),
        @ApiResponse(responseCode = "404", description = "Contacto no encontrado"),
        @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })

    @PatchMapping("/{id}/responder")
    public ResponseEntity<contacto> responderContacto(@PathVariable Long id, @RequestBody Map<String, String> body) {
        try {
            String respuesta = body.get("respuesta");
            contacto contactoExistente = contactoService.responderContacto(id, respuesta);
            return ResponseEntity.ok(contactoExistente);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @Operation(summary = "Crear nuevo contacto", description = "Crea un nuevo contacto con los datos proporcionados.")

    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Contacto creado correctamente"),
        @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })

    @PostMapping
    public ResponseEntity<contacto> crearContacto(@RequestBody contacto nuevoContacto) {
        contacto creado = contactoService.crearContacto(nuevoContacto);
        return ResponseEntity.ok(creado);
    }
}
