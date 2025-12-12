package com.example.qualitywash;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.aspectj.lang.annotation.Before;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.boot.autoconfigure.security.SecurityProperties.User;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.example.qualitywash.model.model_user;
import com.example.qualitywash.repository.UsuarioRepository;
import com.example.qualitywash.service.UsuarioService;

import jakarta.inject.Inject;

@SpringBootTest
public class probandoTest {

    @Mock
    private UsuarioRepository userRepository;

     @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private UsuarioService userService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }


    @Test
    void crearUsuarios_guardarUsuario() {

        model_user user = new model_user();
        user.setNombre("testUser");
        user.setApellido("testApellido");
        user.setEmail("mail@test.com");
        user.setRun("21080951-1");
        user.setPassword("Tucuman2608@");
        user.setTipoUsuario("ADMIN");

        when(passwordEncoder.encode(anyString())).thenReturn("passwordEncriptada123");
        
        when(userRepository.save(any(model_user.class))).thenReturn(user);

        model_user savedUser = userService.crearUsuario(user);

        assertNotNull(savedUser);
        assertEquals("testUser", savedUser.getNombre());
        assertEquals("mail@test.com", savedUser.getEmail());
        assertEquals("ADMIN", savedUser.getTipoUsuario());

        verify(passwordEncoder, times(1)).encode("Tucuman2608@");
        verify(userRepository, times(1)).save(user);
    }
}
