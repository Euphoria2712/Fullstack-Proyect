package com.example.qualitywash.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.qualitywash.dto.loginResponse;
import com.example.qualitywash.security.JwtUtil;
import com.example.qualitywash.dto.loginRequest;

import com.example.qualitywash.service.UsuarioService;

@RestController
@RequestMapping("/api/usuarios")
public class authController {

    @Autowired
    private UsuarioService usuarioService;
    
    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/login")
    public ResponseEntity<loginResponse> login(@RequestBody loginRequest request) {
        String token = usuarioService.login(request.getEmail(), request.getPassword());
        return ResponseEntity.ok(new loginResponse(token));
    }

}
