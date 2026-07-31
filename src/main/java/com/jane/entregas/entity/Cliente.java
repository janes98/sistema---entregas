package com.jane.entregas.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;
 
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.OneToMany;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;


@Entity
@Table(name = "cliente")
public class Cliente {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY) // serial no banco
	@Column(name = "id_cliente")
	private Long idCliente;
	
	@Column(name= "nome_completo", nullable = false, length = 100)
	private String  nomeCompleto;
	
	@Column(name = "email", unique = true, length = 100)
	private String email;
	
	@Column(name = "telefone", length = 20)
	private String telefone;
	
	@Column(name = "data_cadastro", nullable = false)
	private LocalDateTime dataCadastro;
	
	@PrePersist
	public void prePersist() {
		dataCadastro = LocalDateTime.now();
	}
	

	@Column(name = "data_nascimento")
	private LocalDate dataNascimento;
	
	@Column(name = "cpf", unique = true, nullable = false, length = 14)
	private String cpf;
	
	private Boolean ativo = true;
    
	@JsonManagedReference
	@OneToMany(mappedBy = "cliente", cascade = CascadeType.ALL)
	private List<Endereco> enderecos;
	
	
	

//Getters e Setters
    public Long getIdCliente() {
    	return idCliente;
    	
    }
    public void setIdCliente(Long idCliente) {
    	this.idCliente = idCliente;
    	
    } 
    public String getNomeCompleto() {
    	return nomeCompleto;
    	
    }
    public void setNomeCompleto(String nomeCompleto) {
    	this.nomeCompleto = nomeCompleto;
    	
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
    public LocalDateTime getDataCadastro() {
    	return dataCadastro;
    	
    }
    public void setDataCadastro(LocalDateTime dataCadastro) {
    	this.dataCadastro = dataCadastro;
    	
    }
    public LocalDate getDataNascimento() {
    	return dataNascimento;
    	
    }
    public void setDataNascimento(LocalDate dataNascimento) {
    	this.dataNascimento = dataNascimento;
    	
    }
    public String getCpf() {
    	return cpf;
    	
    }
    public void setCpf(String cpf) {
    	this.cpf = cpf;
    	
    }
    public Boolean getAtivo() {
    	return ativo;
    	
    }
    public void setAtivo(Boolean ativo) {
    	this.ativo = ativo;
    	
    }
    
    public List<Endereco> getEnderecos() {
        	return enderecos;
    	
       }
    
    public void setEnderecos(List<Endereco> enderecos) {
      	this.enderecos = enderecos;
      }
    
    
    	
    }