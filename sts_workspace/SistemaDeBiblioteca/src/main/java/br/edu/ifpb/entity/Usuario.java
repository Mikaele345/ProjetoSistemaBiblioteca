package br.edu.ifpb.entity;

	import java.time.LocalDate;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;

	@Entity
	public class Usuario {
	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    private String nome;
	    private String email;
	    private String telefone;
	    private LocalDate dataCadastro;

	    @OneToOne(mappedBy = "usuario", cascade = CascadeType.ALL)
	    private Perfil perfil;

	    @OneToMany(mappedBy = "usuario", cascade = CascadeType.ALL)
	    private List<Emprestimo> emprestimos;

		public Long getId() {
			return id;
		}

		public void setId(Long id) {
			this.id = id;
		}

		public String getNome() {
			return nome;
		}

		public void setNome(String nome) {
			this.nome = nome;
		}

		public String getEmail() {
			return email;
		}

		public void setEmail(String email) {
			this.email = email;
		}

		public String getTelefone() {
			return telefone;
		}

		public void setTelefone(String telefone) {
			this.telefone = telefone;
		}

		public LocalDate getDataCadastro() {
			return dataCadastro;
		}

		public void setDataCadastro(LocalDate dataCadastro) {
			this.dataCadastro = dataCadastro;
		}

		public Perfil getPerfil() {
			return perfil;
		}

		public void setPerfil(Perfil perfil) {
			this.perfil = perfil;
		}

		public List<Emprestimo> getEmprestimos() {
			return emprestimos;
		}

		public void setEmprestimos(List<Emprestimo> emprestimos) {
			this.emprestimos = emprestimos;
		}

	   
	}


