package com.julia.br.service;

import org.springframework.stereotype.Service;

import com.julia.br.dto.ClienteResponseDTO;
import com.julia.br.dto.PedidoRequestDTO;
import com.julia.br.dto.PedidoResponseDTO;
import com.julia.br.entities.Cliente;
import com.julia.br.entities.Pedido;
import com.julia.br.repositories.ClienteRepository;
import com.julia.br.repositories.PedidoRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class PedidoService {

    private final PedidoRepository pedidorepository;
    private final ClienteRepository clienteRepository;

    public PedidoService(PedidoRepository pedidorepository, ClienteRepository clienteRepository) {
        this.pedidorepository = pedidorepository;
        this.clienteRepository = clienteRepository;
    }

    public PedidoResponseDTO getPedidoById(Long id) {
        Pedido pedido = pedidorepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pedido não encontrado"));

        return new PedidoResponseDTO(
                pedido.getId(),
                pedido.getDescricao(),
                pedido.getValorTotal(),
                pedido.getDataPedido()
        );
    }

    public List<PedidoResponseDTO> listar() {
        return pedidorepository.findAll()
                .stream()
                .map(pedido -> new PedidoResponseDTO(
                        pedido.getId(),
                        pedido.getDescricao(),
                        pedido.getValorTotal(),
                        pedido.getDataPedido()
                ))
                .collect(Collectors.toList());
    }

    public PedidoResponseDTO salvar(PedidoRequestDTO dto) {

        Cliente cliente = clienteRepository.findById(dto.getClienteId())
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));

        Pedido pedido = new Pedido();
        pedido.setDescricao(dto.getDescricao());
        pedido.setValorTotal(dto.getValorTotal());
        pedido.setDataPedido(LocalDate.now());
        pedido.setCliente(cliente);

        Pedido salvo = pedidorepository.save(pedido);

        return new PedidoResponseDTO(
                salvo.getId(),
                salvo.getDescricao(),
                salvo.getValorTotal(),
                salvo.getDataPedido()
        );
    }

    // 🔥 BUSCA CORRIGIDA
    public List<ClienteResponseDTO> buscarPorNome(String nome) {

        List<Cliente> clientes = clienteRepository.findByNomeContainingIgnoreCase(nome);

        return clientes.stream()
                .map(cliente -> new ClienteResponseDTO(
                        cliente.getId(),
                        cliente.getNome(),
                        cliente.getEmail()
                ))
                .toList();
    }
}
