package br.edu.ifpb.Controller;

import br.edu.ifpb.entity.Emprestimo;
import br.edu.ifpb.repository.EmprestimoRepository; // Importe o repository
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/emprestimos")
public class EmprestimoController {

    private final EmprestimoRepository emprestimoRepository;

    // Injeção de dependência pelo construtor (prática recomendada)
    @Autowired
    public EmprestimoController(EmprestimoRepository emprestimoRepository) {
        this.emprestimoRepository = emprestimoRepository;
    }

    // Exemplo de método para listar todos os empréstimos
    @GetMapping
    public List<Emprestimo> listarEmprestimos() {
        return emprestimoRepository.findAll();
    }

    // Exemplo de método para criar um novo empréstimo
    @PostMapping
    public Emprestimo criarEmprestimo(@RequestBody Emprestimo novoEmprestimo) {
        return emprestimoRepository.save(novoEmprestimo);
    }
}