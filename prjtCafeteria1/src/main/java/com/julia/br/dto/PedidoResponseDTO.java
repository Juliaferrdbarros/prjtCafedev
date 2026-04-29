
package com.julia.br.dto;


import java.time.LocalDate;

public class PedidoResponseDTO {

    private Long id;
    private String descricao;
    private Double valorTotal;
    private LocalDate dataPedido;

    public PedidoResponseDTO(Long id, String descricao, Double valorTotal, LocalDate dataPedido) {
        this.id = id;
        this.descricao = descricao;
        this.valorTotal = valorTotal;
        this.dataPedido = dataPedido;
    }

    public Long getId() {
        return id;
    }

    public String getDescricao() {
        return descricao;
    }

    public Double getValorTotal() {
        return valorTotal;
    }

    public LocalDate getDataPedido() {
        return dataPedido;
    }


}