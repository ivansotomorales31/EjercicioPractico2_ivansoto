/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ejerciciopractico2.usuarios.controllers;

import com.ejerciciopractico2.usuarios.domain.Rol;
import com.ejerciciopractico2.usuarios.service.RolService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/roles")

/**
 *
 * @author ivann
 */

public class RolController {

    @Autowired
    private RolService rolService;

    // Listar todos los roles
    @GetMapping
    public String listarRoles(Model model) {
        model.addAttribute("roles", rolService.listarRoles());
        return "roles/lista";
    }

    // Mostrar formulario de nuevo rol
    @GetMapping("/nuevo")
    public String mostrarFormularioNuevo(Model model) {
        model.addAttribute("rol", new Rol());
        return "roles/formulario";
    }

    // Guardar un rol
    @PostMapping("/guardar")
    public String guardarRol(@ModelAttribute("rol") Rol rol) {
        rolService.guardarRol(rol);
        return "redirect:/roles";
    }

    // Editar un rol existente
    @GetMapping("/editar/{id}")
    public String editarRol(@PathVariable Long id, Model model) {
        Rol rol = rolService.obtenerRolPorId(id);
        model.addAttribute("rol", rol);
        return "roles/formulario";
    }

    // Eliminar un rol
    @GetMapping("/eliminar/{id}")
    public String eliminarRol(@PathVariable Long id) {
        rolService.eliminarRol(id);
        return "redirect:/roles";
    }
}

