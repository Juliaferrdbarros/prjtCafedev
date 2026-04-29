package com.julia.br.controller;



import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.julia.br.dto.ClienteResponseDTO;
import com.julia.br.dto.PedidoRequestDTO;
import com.julia.br.dto.PedidoResponseDTO;
import com.julia.br.service.PedidoService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

		

			private final PedidoService service;


			public PedidoController(PedidoService service) {
				this.service = service;

			}

			

			@PostMapping
			// Adicione o @Valid antes do @RequestBody
			public PedidoResponseDTO salvar(@Valid @RequestBody PedidoRequestDTO dto) {
			    return service.salvar(dto);
			}

			

			@GetMapping("/{id}")
			public PedidoResponseDTO buscarPorId(@PathVariable Long id) {
				return service.getPedidoById(id);

			}

			

			@GetMapping
			public List<PedidoResponseDTO>listar(){
				return service.listar();

			}
			
			@GetMapping("/buscar")
			public List<ClienteResponseDTO> buscarPorNome(@RequestParam String nome) {
			    return service.buscarPorNome(nome);
			}
		}


