package br.edu.ifpb.Service;


import java.util.List;

import org.springframework.stereotype.Service;

import br.edu.ifpb.entity.Usuario;
import br.edu.ifpb.repository.UsuarioRepository;

@Service
public class UsuarioService {
	private final UsuarioRepository usuarioRepository;

	public UsuarioService(UsuarioRepository usuarioRepository) {
		this.usuarioRepository = usuarioRepository;
	}

	public List<Usuario> listarTodos() {
		return usuarioRepository.findAll();
	}

	public Usuario salvar(Usuario usuario) {
		return usuarioRepository.save(usuario);
	}

	public void deletar(Long id) {
		usuarioRepository.deleteById(id);
	}
}