package com.acme.pedidos_api.dto;

import lombok.Data;

@Data
public class PedidoResponseDTO {
    private String codigoEnvio;
    private String estado;
}
