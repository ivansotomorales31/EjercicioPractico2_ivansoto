

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.ejerciciopractico2.usuarios.service;

import com.ejerciciopractico2.usuarios.domain.Rol;
import java.util.List;

/**
 *
 * @author ivann
 */

public interface RolService {
    List<Rol> listarRoles();
    Rol obtenerRolPorId(Long id);
    Rol guardarRol(Rol rol);
    void eliminarRol(Long id);
}
