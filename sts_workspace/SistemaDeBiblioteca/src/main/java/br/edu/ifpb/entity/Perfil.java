package br.edu.ifpb.entity;
	
	import jakarta.persistence.*;
	import java.time.LocalDate;

	@Entity
	public class Perfil {
	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    private String cpf;
	    private String endereco;
	    private LocalDate dataNascimento;
	    private String sexo;
	    private String preferencias;

	    @OneToOne
	    @JoinColumn(name = "usuario_id")
	    private Usuario usuario;

		public Long getId() {
			return id;
		}

		public void setId(Long id) {
			this.id = id;
		}

		public String getCpf() {
			return cpf;
		}

		public void setCpf(String cpf) {
			this.cpf = cpf;
		}

		public String getEndereco() {
			return endereco;
		}

		public void setEndereco(String endereco) {
			this.endereco = endereco;
		}

		public LocalDate getDataNascimento() {
			return dataNascimento;
		}

		public void setDataNascimento(LocalDate dataNascimento) {
			this.dataNascimento = dataNascimento;
		}

		public String getSexo() {
			return sexo;
		}

		public void setSexo(String sexo) {
			this.sexo = sexo;
		}

		public String getPreferencias() {
			return preferencias;
		}

		public void setPreferencias(String preferencias) {
			this.preferencias = preferencias;
		}

		public Usuario getUsuario() {
			return usuario;
		}

		public void setUsuario(Usuario usuario) {
			this.usuario = usuario;
		}

	   
	}



