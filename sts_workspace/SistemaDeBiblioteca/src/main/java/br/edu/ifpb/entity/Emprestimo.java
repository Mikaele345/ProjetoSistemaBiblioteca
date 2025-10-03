package br.edu.ifpb.entity;
	
	import jakarta.persistence.*;
	import java.time.LocalDate;
import java.util.List;

	@Entity
	public class Emprestimo {
	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    private LocalDate dataEmprestimo;
	    private LocalDate dataDevolucaoPrevista;
	    private LocalDate dataDevolucaoReal;

	    @Enumerated(EnumType.STRING)
	    private StatusEmprestimo status;

	    private String livro;

	    @ManyToOne
	    @JoinColumn(name = "usuario_id")
	    private Usuario usuario;

		public Long getId() {
			return id;
		}

		public void setId(Long id) {
			this.id = id;
		}

		public LocalDate getDataEmprestimo() {
			return dataEmprestimo;
		}

		public void setDataEmprestimo(LocalDate dataEmprestimo) {
			this.dataEmprestimo = dataEmprestimo;
		}

		public LocalDate getDataDevolucaoPrevista() {
			return dataDevolucaoPrevista;
		}

		public void setDataDevolucaoPrevista(LocalDate dataDevolucaoPrevista) {
			this.dataDevolucaoPrevista = dataDevolucaoPrevista;
		}

		public LocalDate getDataDevolucaoReal() {
			return dataDevolucaoReal;
		}

		public void setDataDevolucaoReal(LocalDate dataDevolucaoReal) {
			this.dataDevolucaoReal = dataDevolucaoReal;
		}

		public StatusEmprestimo getStatus() {
			return status;
		}

		public void setStatus(StatusEmprestimo status) {
			this.status = status;
		}

		public String getLivro() {
			return livro;
		}

		public void setLivro(String livro) {
			this.livro = livro;
		}

		public Usuario getUsuario() {
			return usuario;
		}

		public void setUsuario(Usuario usuario) {
			this.usuario = usuario;
		}

		public List<Emprestimo> listarTodos() {
			return null;
		}

		public Emprestimo salvar(Emprestimo emprestimo) {
			return null;
		}
		public Emprestimo buscarPorId(Long id) {
			return null;
		}
		public void deletar(Long id2) {
		
			
		}

		
			
		}

	


