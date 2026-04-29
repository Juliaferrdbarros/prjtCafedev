package com.julia.br.controller;



import org.springframework.web.bind.annotation.*;

import com.julia.br.dto.ClienteRequestDTO;
import com.julia.br.dto.ClienteResponseDTO;
import com.julia.br.service.ClienteService;

import java.util.List;


@RestController
@RequestMapping("/clientes")
public class ClienteController {

    private final ClienteService service;

    public ClienteController(ClienteService service) {
        this.service = service;
    }	

    @PostMapping
    public ClienteResponseDTO salvar(@RequestBody ClienteRequestDTO dto) {
        return service.salvar(dto);
    }

    @GetMapping
    public List<ClienteResponseDTO> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
	public ClienteResponseDTO buscarPorId(@PathVariable Long id) {
		return service.getClienteById(id);

	}
    @GetMapping("/buscar")
    public List<ClienteResponseDTO> buscarPorNome(@RequestParam String nome) {
        return service.buscarPorNome(nome);
    }
}


