package br.ifpb.edu.repository;



import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.ifpb.edu.entity.Empregado;

@Repository
public interface EmpregadoRepository extends JpaRepository<Empregado, Long> {

	boolean existsByEmail(String email);
}