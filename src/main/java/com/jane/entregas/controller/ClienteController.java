package com.jane.entregas.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jane.entregas.entity.Cliente;
import com.jane.entregas.repository.ClienteRepository;
import com.jane.entregas.services.ClienteService;

@RestController
@RequestMapping("/clientes")
public class ClienteController {
	
	@Autowired
	private ClienteService service;
	
	@GetMapping("/ativos")
	public List<Cliente> listarAtivos() {
		return service.listarAtivos();
		
	}
	
	@GetMapping("/inativos")
	public List<Cliente> listarInativos() {
		return service.listarInativos();
		
		
}
	
	@PutMapping("/{id}")
	public Cliente atualizar(@PathVariable Long id, @RequestBody Cliente cliente) {
		return service.atualizar(id, cliente);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<String> excluir(@PathVariable Long id) {
		service.excluir(id);
		return ResponseEntity.ok("Cliente inativado com sucesso");
		
	}
	private final ClienteRepository repository;
	
	public ClienteController(ClienteRepository repository) {
		this.repository = repository;
	}
	
	// GET padrao: lista todos
	
	@GetMapping
	public List<Cliente> listarTodos() {
		return repository.findAll();
		
	}
	
	// Novo GET: busca por ID
	
	@GetMapping("/{id}")
	public Cliente buscarPorId(@PathVariable Long id) {
		return repository.findById(id).orElse(null);
	}
	
	@GetMapping("cpf/{cpf}")
	public ResponseEntity<Cliente> buscarPorCpf(@PathVariable String cpf) {
		return repository.findByCpf(cpf)
				.map(ResponseEntity::ok)
				.orElse(ResponseEntity.notFound().build());
				
		
	}
	
	@PostMapping
	public Cliente salvar(@RequestBody Cliente cliente) {
		return repository.save(cliente);
		
	}

}
