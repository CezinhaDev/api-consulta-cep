package com.ApiCep.demo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import com.ApiCep.demo.dto.CepResultDto;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("consulta-cep")
@Tag(name = "Consulta de CEP", description = "API para consultar informações de endereço a partir de um CEP, usando a API ViaCEP.")
public class ConsultaCepController {

    @GetMapping("/{cep}")
    @Operation(
        summary = "Consultar CEP",
        description = "Retorna informações detalhadas de endereço (logradouro, bairro, cidade, UF, etc.) com base no CEP informado."
    )
    public CepResultDto consultaCep(@PathVariable("cep") String cep) {
        RestTemplate restTemplate = new RestTemplate();
        ResponseEntity<CepResultDto> resp =
                restTemplate.getForEntity(
                        String.format("https://viacep.com.br/ws/%s/json/", cep),
                        CepResultDto.class);
        return resp.getBody();
    }
}
