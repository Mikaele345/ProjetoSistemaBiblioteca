package br.edu.ifpb.biblioteca.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.edu.ifpb.biblioteca.entity.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {




}

