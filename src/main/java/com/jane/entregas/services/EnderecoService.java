package com.jane.entregas.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.jane.entregas.entity.Endereco;
import com.jane.entregas.repository.EnderecoRepository;

@Service
public class EnderecoService {
	
	private final EnderecoRepository repository;
	
	// Injecao via construtor (boa pratica)    
	public EnderecoService(EnderecoRepository repository) {
		this.repository = repository;
		
	}
	// soft delete: marca como inativo         
	
	public void excluir(Long id) {
		Endereco endereco = repository.findById(id) 
				.orElseThrow(() -> new RuntimeException("Endereço não encontrado")); 
		endereco.setAtivo(false); // marca como inativo
		repository.save(endereco);
	}
	
	public List<Endereco> listarAtivos() {
		return repository.findByAtivoTrue();
	}
	public List<Endereco> listarTodos() {
		return repository.findAll();
		
	}
	
	// listar inativos
	public List<Endereco> listarInativos() {
		return repository.findByAtivoFalse();
		
	}
	
	public Endereco buscarPorId(Long id) {
		return repository.findById(id).orElse(null);
		
	}
	
	public Endereco salvar(Endereco endereco) {
		// Aqui voce pode validar CEP, estado, etc.
		return repository.save(endereco);
		
	}
	
	public List<Endereco> buscarPorCidade(String cidade) {
		return repository.findByCidade(cidade);
		
		
	}

}
