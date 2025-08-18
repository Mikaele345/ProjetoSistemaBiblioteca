package br.ifpb.edu.controller;





import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import br.ifpb.edu.entity.Empregado;
import br.ifpb.edu.service.EmpregadoService;

@Controller
@RequestMapping("/empregados")
public class EmpregadoController {

	@Autowired
	private EmpregadoService empregadoService;

	@GetMapping("/listar")
	public String listarEmpregados(Model model) {
		model.addAttribute("empregados", empregadoService.listarTodos());
		return "listarEmpregado";
	}

	@GetMapping("/form")
	public String mostrarFormularioDeCadastro(Model model) {
		model.addAttribute("empregado", new Empregado());
		model.addAttribute("pageTitle", "Cadastrar Novo Empregado");
		return "cadastrarEmpregado";
	}

	@PostMapping("save")

	public String saveEmpregado(@ModelAttribute Empregado empregado, Model model) {	

		if (empregadoService.existsByEmail(empregado.getEmail())) {

			model.addAttribute("mensagemErro", "Empregado com Email " + empregado.getEmail() + " já cadastrado.");

			return "cadastrarEmpregado";

		} else {			

			empregadoService.salvar(empregado);

		}

		model.addAttribute("mensagemSucesso", "Empregado com Email" + empregado.getEmail() + "cadastrado com sucesso!");

		return "cadastrarEmpregado";

	}

	@GetMapping("/editar/{id}")
	public String mostrarFormularioDeEdicao(@PathVariable Long id, Model model, RedirectAttributes attributes) {
		return empregadoService.buscarPorId(id)
				.map(empregado -> {
					model.addAttribute("empregado", empregado);
					model.addAttribute("pageTitle", "Editar Empregado");
					return "cadastrarEmpregado";
				})
				.orElseGet(() -> {
					attributes.addFlashAttribute("erro", "Empregado não encontrado!");
					return "cadastrarEmpregado";
				});
	}

	@GetMapping("/deletar/{id}")
	public String deletarEmpregado(@PathVariable Long id, RedirectAttributes attributes) {
		if (empregadoService.buscarPorId(id).isPresent()) {
			empregadoService.deletarPorId(id);
			attributes.addFlashAttribute("mensagem", "Empregado deletado com sucesso!");
		} else {
			attributes.addFlashAttribute("erro", "Empregado não encontrado para deleção!");
		}
		return "cadastrarEmpregado";
	}
}