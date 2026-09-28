package com.Perfuma2s.Perfuma2s.repository;

import com.Perfuma2s.Perfuma2s.model.Usuarios;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UsuariosRepository extends JpaRepository<Usuarios, Long> {

    Optional<Usuarios> findByCorreo(String correo);

}