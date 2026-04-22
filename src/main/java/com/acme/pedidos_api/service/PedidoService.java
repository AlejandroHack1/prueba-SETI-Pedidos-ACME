package com.acme.pedidos_api.service;

import com.acme.pedidos_api.client.PedidoClient;
import com.acme.pedidos_api.dto.PedidoRequestDTO;
import com.acme.pedidos_api.dto.PedidoResponseDTO;
import org.springframework.stereotype.Service;
import org.w3c.dom.Document;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.ByteArrayInputStream;
import java.io.InputStream;

@Service
public class PedidoService {

    private final PedidoClient client;

    public PedidoService(PedidoClient client) {
        this.client = client;
    }

    /*public PedidoResponseDTO procesarPedido(PedidoRequestDTO request) {

        String xml = convertirAxml(request);

        String responseXml = client.enviar(xml);

        return convertirAJson(responseXml);
    }*/

    public PedidoResponseDTO procesarPedido(PedidoRequestDTO request) {

        String xmlResponse = """
        <EnvioPedidoResponse>
            <Codigo>80375472</Codigo>
            <Mensaje>Entregado exitosamente al cliente</Mensaje>
        </EnvioPedidoResponse>
    """;

        return convertirAJson(xmlResponse);
    }

    public String convertirAxml(PedidoRequestDTO r) {

        StringBuilder xml = new StringBuilder();

        xml.append("<EnvioPedidoRequest>");
        xml.append("<pedido>").append(r.getNumPedido()).append("</pedido>");
        xml.append("<Cantidad>").append(r.getCantidadPedido()).append("</Cantidad>");
        xml.append("<EAN>").append(r.getCodigoEAN()).append("</EAN>");
        xml.append("<Producto>").append(r.getNombreProducto()).append("</Producto>");
        xml.append("<Cedula>").append(r.getNumDocumento()).append("</Cedula>");
        xml.append("<Direccion>").append(r.getDireccion()).append("</Direccion>");
        xml.append("</EnvioPedidoRequest>");

        return xml.toString();
    }

    public PedidoResponseDTO convertirAJson(String xmlResponse) {

        PedidoResponseDTO response = new PedidoResponseDTO();

        try {
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();

            InputStream is = new ByteArrayInputStream(xmlResponse.getBytes());
            Document doc = builder.parse(is);

            String codigo = doc.getElementsByTagName("Codigo")
                    .item(0)
                    .getTextContent();

            String mensaje = doc.getElementsByTagName("Mensaje")
                    .item(0)
                    .getTextContent();

            response.setCodigoEnvio(codigo);
            response.setEstado(mensaje);

        } catch (Exception e) {
            throw new RuntimeException("Error convirtiendo XML a JSON", e);
        }

        return response;
    }
}