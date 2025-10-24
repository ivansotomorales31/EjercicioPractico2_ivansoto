/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.ejercicio.biblioteca.repository;
import com.ejercicio.biblioteca.domain.Libro;
import org.springframework.data.jpa.repository.JpaRepository;
/**
 *
 * @author ivann
 */

public interface LibroRepository extends JpaRepository<Libro, Long> {
}

