package com.acme.pedidos_api.client;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class PedidoClient {

    private final RestTemplate restTemplate;

    private static final String URL =
            "https://run.mocky.io/v3/19217075-6d4e-4818-98bc-416d1feb7b84";

    public PedidoClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public String enviar(String xml) {

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.TEXT_XML);

        HttpEntity<String> request = new HttpEntity<>(xml, headers);

        return restTemplate.postForObject(URL, request, String.class);
    }
}