package com.julia.br.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class PedidoRequestDTO {

	@NotBlank(message = "A descrição é obrigatória")
    private String descricao;
	
	@Positive(message = "O valor deve ser maior que zero")
	@NotNull(message = "O valor é obrigatório")
    private Double valorTotal;
	
	@NotNull(message = "O ID do cliente é obrigatório")
    private Long clienteId;

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Double getValorTotal() {
        return valorTotal;
    }

    public void setValorTotal(Double valorTotal) {
        this.valorTotal = valorTotal;
    }

    public Long getClienteId() {
        return clienteId;
    }

    public void setClienteId(Long clienteId) {
        this.clienteId = clienteId;
    }
}