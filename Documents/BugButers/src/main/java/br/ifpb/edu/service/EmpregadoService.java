package br.ifpb.edu.service;


import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.ifpb.edu.entity.Empregado;
import br.ifpb.edu.repository.EmpregadoRepository;

@Service
public class EmpregadoService{

    @Autowired
    protected EmpregadoRepository empregadoRepository;

   
    public List<Empregado> listarTodos() {
        return empregadoRepository.findAll();
    }

    public Empregado salvar(Empregado empregado) {
        return empregadoRepository.save(empregado);
    }

    public Optional<Empregado> buscarPorId(Long id) {
        return empregadoRepository.findById(id);
    }

    public void deletarPorId(Long id) {
        empregadoRepository.deleteById(id);
    }
    
    public boolean existsByEmail(String email) {
    	return empregadoRepository.existsByEmail(email);
    }
}