package com.example.qualitywash.service;

import java.util.List;
import java.util.NoSuchElementException;

import javax.management.RuntimeErrorException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.example.qualitywash.model.model_user;
import com.example.qualitywash.repository.UsuarioRepository;
import com.example.qualitywash.security.JwtUtil;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public model_user crearUsuario(model_user usuario) {
        usuario.setPassword(passwordEncoder.encode(usuario.getPassword()));
        return usuarioRepository.save(usuario);
    }

    public List<model_user> obtenerUsuarios() {
        return usuarioRepository.findAll();
    }

    public model_user actualizarUsuario(Long id, model_user datosActualizados, String emailToken) {

        model_user usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        boolean esAdmin = usuario.getTipoUsuario().equals("ADMIN");

        if (!esAdmin && !usuario.getEmail().equals(emailToken)) {
            throw new RuntimeException("No tienes permiso para modificar este usuario");
        }

        usuario.setNombre(datosActualizados.getNombre());
        usuario.setApellido(datosActualizados.getApellido());
        usuario.setTelefono(datosActualizados.getTelefono());
        usuario.setDireccion(datosActualizados.getDireccion());
        usuario.setFechaNacimiento(datosActualizados.getFechaNacimiento());

        if (datosActualizados.getPassword() != null && !datosActualizados.getPassword().isEmpty()) {
            usuario.setPassword(passwordEncoder.encode(datosActualizados.getPassword()));
        }

        return usuarioRepository.save(usuario);
    }

    public String login(String email, String password) {
        model_user usuario = usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        if (!passwordEncoder.matches(password, usuario.getPassword())) {
            throw new RuntimeException("Contraseña incorrecta");
        }

        return jwtUtil.generateToken(usuario.getEmail(), usuario.getTipoUsuario());
    }

    public model_user obtenerUsuarioPorId(Long id) {
        return usuarioRepository.findById(id).orElse(null);
    }

    public model_user obtenerUsuarioPorEmail(String email) {
        return usuarioRepository.findByEmail(email).orElse(null);
    }

     public model_user resetPasswordPublic(String email, String run, String newPassword) {
        model_user usuario = usuarioRepository.findByEmail(email)
                .orElseThrow(NoSuchElementException::new);
        if (!usuario.getRun().equals(run)) {
            throw new IllegalArgumentException();
        }
        usuario.setPassword(passwordEncoder.encode(newPassword));
        return usuarioRepository.save(usuario);
    }
}



