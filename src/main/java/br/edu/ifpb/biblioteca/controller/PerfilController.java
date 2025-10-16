package br.edu.ifpb.biblioteca.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import br.edu.ifpb.biblioteca.entity.Perfil;
import br.edu.ifpb.biblioteca.service.PerfilService;

@Controller
@RequestMapping("/perfis")
public class PerfilController {

    private final PerfilService service;

    public PerfilController(PerfilService service) {
        this.service = service;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("perfis", service.listar());
        return "listarPerfil";
    }

    @GetMapping("/cadastrar")
    public String cadastrarForm(Model model) {
        model.addAttribute("perfil", new Perfil());
        return "cadastrarPerfil";
    }

    @PostMapping("/salvar")
    public String salvar(@ModelAttribute Perfil perfil) {
        service.salvar(perfil);
        return "redirect:/perfis";
    }

    @GetMapping("/deletar/{id}")
    public String deletar(@PathVariable Long id) {
        service.deletar(id);
        return "redirect:/perfis";
    }
}
