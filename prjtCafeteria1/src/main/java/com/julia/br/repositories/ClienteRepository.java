package com.julia.br.repositories;


import org.springframework.data.jpa.repository.JpaRepository;

import com.julia.br.entities.Cliente;

import java.util.List;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {


	    List<Cliente> findByNomeContainingIgnoreCase(String nome);
	    
    default Cliente buscarPorId(Long id) {
        return findById(id)
            .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));
    }
}