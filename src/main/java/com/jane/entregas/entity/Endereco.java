package com.jane.entregas.entity;


import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;


@Entity 
@Table(name = "endereco")
public class Endereco {
	 
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY) // SERIAL no banco 
	@Column(name= "id_endereco")
	private Long idEndereco;
	
	@Column(name = "tipo_endereco", length = 30)
	private String tipoEndereco;
	
	@Column(name = "logradouro", nullable = false, length = 100)
	private String logradouro;
	
	@Column(name = "numero", length = 10)
	private String numero;
	
	@Column(name = "bairro", length = 50)
	private String bairro;
	
	@Column(nullable = false, length = 50)
	private String cidade;
	
	@Column(name = "estado", length = 2)
	private String estado;
	
	@Column(name = "cep", length = 10)
	private String cep;
	
	@Column(name = "referencia",length = 100)
	private String referencia;
	
	  @JsonBackReference
	  @ManyToOne
	  @JoinColumn(name = "id_cliente")
	  private Cliente cliente;
	
	
	  private boolean ativo = true;
	    public Boolean getAtivo() {
	    	return ativo;
	    	
	    }


    public Cliente getCliente() {
		return cliente;
	}
	public void setCliente(Cliente cliente) {
		this.cliente = cliente;
	}
	//Getters e Setters
    public Long getIdEndereco() {
    	return idEndereco;
    	
    }
    public void setIdEndereco(Long idEndereco) {
    	this.idEndereco = idEndereco;
    	
    }
    public String getTipoEndereco() {
    	return tipoEndereco;
    	
    }
    public void setTipoEndereco(String tipoEndereco) {
    	this.tipoEndereco = tipoEndereco;
    	
    }
    public String getLogradouro() {
    	return logradouro;
    	
    }
    public void setLogradouro(String logradouro) {
    	this.logradouro = logradouro;
    	
    }
    public String getNumero() {
    	return numero;
    	
    }
    public void setNumero(String numero) {
    	this.numero = numero;
    	
    }
    public String getBairro() {
    	return bairro;
    	
    }
    public void setBairro(String bairro) {
    	this.bairro = bairro;
    	
    }
    public String getCidade() {
    	return cidade;
    	
    }
    public void setCidade(String cidade) {
    	this.cidade = cidade;
    	
    }
    public String getEstado() {
    	return estado;
    	
    }
    public void setEstado(String estado) {
    	this.estado = estado;
    	
    }
    public String getCep() {
    	return cep;
    	
    }
    public void setCep(String cep) {
    	this.cep = cep;
    	
    }
    public String getReferencia() {
    	return referencia;
    	
    }
    public void setReferencia(String referencia) {
    	this.referencia = referencia;
    	
    }
   
    public void setAtivo(Boolean ativo) {
    	this.ativo = ativo;
    	
    }
    
    
    
}
    
    

    