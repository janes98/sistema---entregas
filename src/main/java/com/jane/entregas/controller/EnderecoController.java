package com.jane.entregas.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jane.entregas.entity.Endereco;
import com.jane.entregas.services.EnderecoService;

@RestController
@RequestMapping("/enderecos")
public class EnderecoController {
	
	private final EnderecoService service;
	
	public EnderecoController(EnderecoService service) {
		this.service = service;
		
		
	}
	
	// lista todos os enderecos(ativos e inativos)
	@GetMapping
	public List<Endereco> listarTodos() {
		return service.listarTodos();
	}
	
	//lista apenas os enderecos ativos 
	@GetMapping("/ativos") 
	public List<Endereco> listarAtivos() {
		return service.listarAtivos();
	}
	
	// Busca endereco por ID
     @GetMapping("/{id}")
	    public Endereco buscarPorId(@PathVariable Long id) {
	        return service.buscarPorId(id);
	    }

	// Salva novo endereco
    @PostMapping
    public Endereco salvar(@RequestBody Endereco endereco) {
        return service.salvar(endereco);
    }
	//Atualiza endereco existente
	@PutMapping("/{id}") 
	public Endereco atualizar(@PathVariable Long id, @RequestBody Endereco endereco) {
		return service.atualizar(id, endereco);
			
		}
	
	// soft delete: marca como inativo]
	
	@DeleteMapping("/{id}")
	public void excluir(@PathVariable Long id) {
		service.excluir(id);
		
		
	}
	// Busca por cidade
	
	@GetMapping("/cidade/{cidade}")
	public List<Endereco> buscarPorCidade(@PathVariable String cidade) {
				return service.buscarPorCidade(cidade);
	}
	
	

}
