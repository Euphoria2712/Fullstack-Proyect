package com.example.qualitywash.repository;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.qualitywash.model.model_user;

public interface UsuarioRepository extends JpaRepository<model_user, Long> {

    Optional<model_user> findByEmail(String email);
}
