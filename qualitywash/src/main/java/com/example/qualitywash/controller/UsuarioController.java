package com.example.qualitywash.controller;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.security.oauth2.resource.OAuth2ResourceServerProperties.Jwt;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.qualitywash.dto.ResetPasswordRequest;
import com.example.qualitywash.model.model_user;
import com.example.qualitywash.repository.UsuarioRepository;
import com.example.qualitywash.security.JwtUtil;
import com.example.qualitywash.service.UsuarioService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;

@RestController
@RequestMapping("/api/usuarios")
@Tag(name = "Usuario Controller", description = "Operaciones relacionadas con la gestión de usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private JwtUtil jwtUtil;

    @Operation(summary = "Crear un nuevo usuario",
                description = "Este endpoint permite crear un nuevo usuario en el sistema.")

    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Usuario creado exitosamente"),
        @ApiResponse(responseCode = "400", description = "Solicitud inválida")
    })

    @PostMapping
    public ResponseEntity<model_user> crearUsuario(@RequestBody model_user usuario) {
        model_user nuevoUsuario = usuarioService.crearUsuario(usuario);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoUsuario);
    }

    @Operation(summary = "Actualizar un usuario existente",
                description = "Este endpoint permite actualizar la información de un usuario existente.")
    
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Usuario actualizado exitosamente"),
        @ApiResponse(responseCode = "404", description = "Usuario no encontrado"),
        @ApiResponse(responseCode = "401", description = "No autorizado para actualizar este usuario")
    })

    @PutMapping("/actualizar/{id}")
    public ResponseEntity<?> actualizarUsuario(
            @PathVariable Long id,
            @RequestBody model_user datosActualizados,
            @RequestHeader("Authorization") String authHeader) {

        String token = authHeader.substring(7);
        String emailToken = jwtUtil.obtenerEmailToker(token);

        model_user usuarioActualizado = usuarioService.actualizarUsuario(id, datosActualizados, emailToken);
        return ResponseEntity.ok(usuarioActualizado);
    }

    @Operation(summary = "Restablecer la contraseña de un usuario",
                description = "Este endpoint permite a un usuario restablecer su contraseña proporcionando su email y RUN.")
    
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Contraseña restablecida exitosamente"),
        @ApiResponse(responseCode = "404", description = "Usuario no encontrado"),
        @ApiResponse(responseCode = "401", description = "RUN inválido")
    })

    @PutMapping("/reset-password")
    public ResponseEntity<?> resetPasswordPublico(@RequestBody ResetPasswordRequest request) {
        try {
            model_user actualizado = usuarioService.resetPasswordPublic(
                request.getEmail(), request.getRun(), request.getNewPassword()
            );
            return ResponseEntity.ok(actualizado);
        } catch (NoSuchElementException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Usuario no encontrado");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("RUN inválido");
        }
    }

    @Operation(summary = "Obtener todos los usuarios",
                description = "Este endpoint permite obtener una lista de todos los usuarios registrados en el sistema.")
    
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Lista de usuarios obtenida exitosamente")
    })

    @GetMapping("/obtenerUsuarios")
    public ResponseEntity<List<model_user>> obtenerUsuarios() {

        List<model_user> usuarios = usuarioService.obtenerUsuarios();
        return ResponseEntity.ok(usuarios);

    }

    @Operation(summary = "Obtener un usuario por ID",
                description = "Este endpoint permite obtener la información de un usuario específico mediante su ID.")
    
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Usuario obtenido exitosamente"),
        @ApiResponse(responseCode = "404", description = "Usuario no encontrado")
    })

    @GetMapping("/usuarios/{id}")
    public ResponseEntity<?> obtenerUsuarioPorId(@PathVariable Integer id) {
        return ResponseEntity.ok("Usuario con ID: " + id);
    }

    @Operation(summary = "Obtener un usuario por ID",
                description = "Este endpoint permite obtener la información de un usuario específico mediante su ID.")
            
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Usuario obtenido exitosamente"),
        @ApiResponse(responseCode = "404", description = "Usuario no encontrado")
    })

    @GetMapping("/{id}")
    public ResponseEntity<model_user> obtenerUsuarioPorId(@PathVariable Long id) {
        model_user usuario = usuarioService.obtenerUsuarioPorId(id);
        if (usuario == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(usuario);
    }

    @Operation(summary = "Obtener un usuario por email",
                description = "Este endpoint permite obtener la información de un usuario específico mediante su email.")
    
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Usuario obtenido exitosamente"),
        @ApiResponse(responseCode = "404", description = "Usuario no encontrado")
    })

    @GetMapping("/email/{email}")
    public ResponseEntity<model_user> obtenerUsuarioPorEmail(@PathVariable String email) {
        model_user usuario = usuarioService.obtenerUsuarioPorEmail(email);
        if (usuario == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(usuario);
    }

    @Operation(summary = "Eliminar un usuario por ID",
                description = "Este endpoint permite eliminar un usuario específico mediante su ID.")

    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "Usuario eliminado exitosamente"),
        @ApiResponse(responseCode = "404", description = "Usuario no encontrado")
    })

    @DeleteMapping("/api/usuarios/eliminar/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") Long id) {
        if (!usuarioRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        usuarioRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
