package com.jane.entregas.services;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jane.entregas.entity.Cliente;
import com.jane.entregas.repository.ClienteRepository;

@Service
public class ClienteService {
	
	@Autowired
	private ClienteRepository repository;
	
	public Cliente atualizar(Long id, Cliente cliente) {
		Cliente existente = repository.findById(id)
				.orElseThrow(() -> new RuntimeException("Cliente não encontrado"));
		existente.setNomeCompleto(cliente.getNomeCompleto());;
		existente.setEmail(cliente.getEmail());
		existente.setTelefone(cliente.getTelefone());
		existente.setDataNascimento(cliente.getDataNascimento());
		existente.setCpf(cliente.getCpf());
		existente.setAtivo(cliente.getAtivo());
		
		
		return repository.save(existente);
	}
	
	
	
	public void excluir(Long id) {
		Cliente cliente = repository.findById(id)
				.orElseThrow(() -> new RuntimeException("Cliente não encontrado"));
		cliente.setAtivo(false); //marca como inativo 
		repository.save(cliente);
		
	}
	
	public ClienteService(ClienteRepository repository) {
		this.repository = repository;
		
	}
	
	public List<Cliente> listarTodos() {
		return repository.findAll();	
	
	}
	
	public Cliente buscarPorId(Long id) {
		return repository.findById(id).orElse(null);
		
		
	}
	
	public Cliente salvar(Cliente cliente) {
		// Aqui voce pode validar CPF, email, etc.
		return repository.save(cliente);
		
	}
	
	public Cliente buscarPorCpf(String cpf) {
		return repository.findByCpf(cpf).orElse(null);
		
	}
	
	//Aqui entra o novo método
	public List<Cliente> listarAtivos() {
		return repository.findByAtivoTrue();
		
	}
	
     //Aqui lista clientes inativos
	public List<Cliente> listarInativos() {
		return repository.findByAtivoFalse();
		
		
	}
	
	
}
