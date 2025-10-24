/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.ejercicio.biblioteca.repository;
import com.ejercicio.biblioteca.domain.Queja;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author ivann
 */

public interface QuejaRepository extends JpaRepository<Queja, Long> {
}
