package com.acme.pedidos_api.controller;

import com.acme.pedidos_api.dto.PedidoRequestDTO;
import com.acme.pedidos_api.dto.PedidoResponseDTO;
import com.acme.pedidos_api.service.PedidoService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {

    private final PedidoService service;

    public PedidoController(PedidoService service) {
        this.service = service;
    }

    @PostMapping
    public PedidoResponseDTO enviar(@RequestBody PedidoRequestDTO request) {
        return service.procesarPedido(request);
    }
}