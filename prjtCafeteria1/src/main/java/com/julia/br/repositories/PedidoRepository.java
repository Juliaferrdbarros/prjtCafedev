package com.julia.br.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.julia.br.entities.Pedido;


public interface PedidoRepository extends JpaRepository<Pedido, Long> {

}