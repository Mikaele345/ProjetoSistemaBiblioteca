package br.edu.ifpb.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import br.edu.ifpb.entity.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
}
