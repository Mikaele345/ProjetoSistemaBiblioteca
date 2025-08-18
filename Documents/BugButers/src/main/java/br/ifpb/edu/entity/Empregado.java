package br.ifpb.edu.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "empregados")
public class Empregado {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotEmpty(message = "O nome é obrigatório.")
    @Size(min = 3, message = "O nome deve ter no mínimo 3 caracteres.")
    @Column(nullable = false)
    private String nome;

    @NotEmpty(message = "O email é obrigatório.")
    @Email(message = "O email deve ser válido.")
    @Column(nullable = false, unique = true)
    private String email;

    @NotEmpty(message = "O cargo é obrigatório.")
    @Column(nullable = false)
    private String cargo;

  //  @NotNull(message = "O salário é obrigatório.")
   // @DecimalMin(value = "0.0", inclusive = false, message = "O salário deve ser maior que zero.")
    @Column(nullable = false)
    private BigDecimal salario;

  //  @NotNull(message = "A data de admissão é obrigatória.")
  //  @PastOrPresent(message = "A data de admissão não pode ser no futuro.")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @Column(nullable = false)
    private LocalDate dataAdmissao;

    // Getters e Setters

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

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public BigDecimal getSalario() {
        return salario;
    }

    public void setSalario(BigDecimal salario) {
        this.salario = salario;
    }

    public LocalDate getDataAdmissao() {
        return dataAdmissao;
    }

    public void setDataAdmissao(LocalDate dataAdmissao) {
        this.dataAdmissao = dataAdmissao;
    }
}