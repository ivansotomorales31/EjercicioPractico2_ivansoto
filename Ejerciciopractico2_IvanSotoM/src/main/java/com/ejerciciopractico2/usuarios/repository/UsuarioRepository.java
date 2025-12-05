/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.ejerciciopractico2.usuarios.repository;

import com.ejerciciopractico2.usuarios.domain.Usuario;
import com.ejerciciopractico2.usuarios.domain.Rol;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository

/**
 *
 * @author ivann
 */

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    // Consultas personalizadas
    List<Usuario> findByRol(Rol rol);

    List<Usuario> findByFechaCreacionBetween(LocalDate desde, LocalDate hasta);

    List<Usuario> findByCorreoContainingIgnoreCaseOrNombreContainingIgnoreCase(String correo, String nombre);

    Long countByActivoTrue();

    Long countByActivoFalse();

    List<Usuario> findAllByOrderByFechaCreacionDesc();
}

