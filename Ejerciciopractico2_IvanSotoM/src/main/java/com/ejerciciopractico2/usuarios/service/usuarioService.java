/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */

package com.ejerciciopractico2.usuarios.service;

import com.ejerciciopractico2.usuarios.domain.Usuario;

import java.util.List;
import java.util.Optional;

/**
 *
 * @author ivann
 */

public interface usuarioService {

    List<Usuario> listarTodos();

    Optional<Usuario> buscarPorId(Long id);

    Usuario guardar(Usuario usuario);

    void eliminar(Long id);

    public List<Usuario> listarUsuarios();

    public void guardarUsuario(Usuario usuario);

    public Usuario obtenerUsuarioPorId(Long id);

    public void eliminarUsuario(Long id);
}

