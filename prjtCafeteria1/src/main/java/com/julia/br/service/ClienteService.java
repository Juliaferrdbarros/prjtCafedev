package com.julia.br.service;

import java.util.List;
import org.springframework.stereotype.Service;

import com.julia.br.dto.ClienteRequestDTO;
import com.julia.br.dto.ClienteResponseDTO;
import com.julia.br.entities.Cliente;
import com.julia.br.repositories.ClienteRepository;

@Service
public class ClienteService {

	private final ClienteRepository clienterepository;
	
	public ClienteService(ClienteRepository clienterepository) {
		this.clienterepository = clienterepository;

	}

	public ClienteResponseDTO salvar(ClienteRequestDTO dto) {
		Cliente cliente = new Cliente();
		cliente.setNome(dto.getNome());
		cliente.setEmail(dto.getEmail());
		
	


		Cliente salvo = clienterepository.save(cliente);
		return new 	ClienteResponseDTO(
				salvo.getId(),
				salvo.getNome(),
				salvo.getEmail()

				);

	}
	
	public 	ClienteResponseDTO getClienteById(Long id) {
		Cliente cliente = clienterepository.findById(id).orElseThrow(()-> new RuntimeException("Usuario não encontrado"));

		return new 	ClienteResponseDTO (
			cliente.getId(),
			cliente.getNome(),
			cliente.getEmail()

			);

	}
	
	
	public List<ClienteResponseDTO> buscarPorNome(String nome) {

	    List<Cliente> clientes = clienterepository.findByNomeContainingIgnoreCase(nome);

	    return clientes.stream()
	            .map(cliente -> new ClienteResponseDTO(
	                    cliente.getId(),
	                    cliente.getNome(),
	                    cliente.getEmail()
	            ))
	            .toList();
	}
	public List<ClienteResponseDTO> listar() {

	    return clienterepository.findAll()
	            .stream()
	            .map(cliente -> new ClienteResponseDTO(
	                    cliente.getId(),
	                    cliente.getNome(),
	                    cliente.getEmail()
	            ))
	            .toList();
	}
}
	
	
	

