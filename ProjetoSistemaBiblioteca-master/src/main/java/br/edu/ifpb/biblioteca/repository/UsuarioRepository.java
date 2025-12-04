package br.edu.ifpb.biblioteca.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import br.edu.ifpb.biblioteca.entity.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    // retorna um usuario com seus emprestimos associadas
    @Query("SELECT u FROM Usuario u LEFT JOIN FETCH u.emprestimos WHERE u.id = :id")
    Usuario findByIdWithEmprestimos(@Param("id") Long id);

    Optional<Usuario> findByLogin(String login);

    List<Usuario> findByPerfilIsNull();
}

