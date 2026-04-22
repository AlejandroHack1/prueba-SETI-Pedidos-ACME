package com.acme.pedidos_api.dto;

import lombok.Data;

@Data
public class PedidoRequestDTO {
    private String numPedido;
    private int cantidadPedido;
    private String codigoEAN;
    private String nombreProducto;
    private String numDocumento;
    private String direccion;
}
