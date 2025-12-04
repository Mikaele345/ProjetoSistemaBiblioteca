package br.edu.ifpb.biblioteca.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import br.edu.ifpb.biblioteca.entity.Role;
import br.edu.ifpb.biblioteca.entity.Usuario;
import br.edu.ifpb.biblioteca.service.RoleService;
import br.edu.ifpb.biblioteca.service.UsuarioService;

@Controller
@RequestMapping("/usuarios")
public class UsuarioController {

    @Autowired
    protected UsuarioService service;
    @Autowired
    protected RoleService roleService;
    @Autowired
	private PasswordEncoder passwordEncoder;

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("usuarios", service.listar());
        return "listarUsuario";
    }

    // lista de roles para o formulario de usuario
    private void roles(Model model) {
		List<Role> roles = roleService.listar();
		model.addAttribute("roles", roles);
	}

    @GetMapping("/cadastrar")
    public String cadastrarForm(Model model) {
        // lista de roles para o formulario de usuario
        roles(model);
        model.addAttribute("usuario", new Usuario());
        return "cadastrarUsuario";
    }

    @PostMapping("/salvar")
    public String salvar(@ModelAttribute Usuario usuario) {
        //criptografa a senha antes de salvar
        usuario.setSenha(passwordEncoder.encode(usuario.getSenha()));
        service.salvar(usuario);
        return "redirect:/usuarios";
    }


    @GetMapping("/deletar/{id}")
    public String deletar(@PathVariable Long id) {
        service.deletar(id);
        return "redirect:/usuarios";
    }
}
