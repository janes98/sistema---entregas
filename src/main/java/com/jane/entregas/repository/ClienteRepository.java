package com.jane.entregas.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jane.entregas.entity.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long > {
	
	Optional<Cliente> findByCpf(String cpf);
	List<Cliente> findByAtivoTrue();
	List<Cliente> findByAtivoFalse();

}


