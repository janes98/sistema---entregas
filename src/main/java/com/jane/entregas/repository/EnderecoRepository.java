package com.jane.entregas.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;


import com.jane.entregas.entity.Endereco;

public interface EnderecoRepository extends JpaRepository<Endereco, Long> {
	List<Endereco> findByCidadeIgnoreCase(String cidade);
    List<Endereco> findByAtivoTrue();
    List<Endereco> findByAtivoFalse(); // para listar inativos 
}
