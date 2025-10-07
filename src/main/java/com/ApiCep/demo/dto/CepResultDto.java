package com.ApiCep.demo.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Dados retornados pela API de CEP")
public class CepResultDto {

    @Schema(description = "CEP formatado", example = "01001-000") // 
    private String cep;

    @Schema(description = "Nome da rua ou logradouro", example = "Praça da Sé")
    private String logradouro;

    @Schema(description = "Complemento do endereço", example = "lado ímpar")
    private String complemento;

    @Schema(description = "Nome do bairro", example = "Sé")
    private String bairro;

    @Schema(description = "Nome da cidade", example = "São Paulo")
    private String localidade;

    @Schema(description = "Sigla do estado", example = "SP")
    private String uf;

    @Schema(description = "Código IBGE do município", example = "3550308")
    private String ibge;

    @Schema(description = "Código GIA", example = "1004")
    private String gia;

    @Schema(description = "Código DDD", example = "11")
    private String ddd;

    @Schema(description = "Código SIAFI", example = "7107")
    private String siafi;

    public String getCep() {
        return cep;
    }

    public void setCep(String cep) {
        this.cep = cep;
    }

    public String getLogradouro() {
        return logradouro;
    }

    public void setLogradouro(String logradouro) {
        this.logradouro = logradouro;
    }

    public String getComplemento() {
        return complemento;
    }

    public void setComplemento(String complemento) {
        this.complemento = complemento;
    }

    public String getBairro() {
        return bairro;
    }

    public void setBairro(String bairro) {
        this.bairro = bairro;
    }

    public String getLocalidade() {
        return localidade;
    }

    public void setLocalidade(String localidade) {
        this.localidade = localidade;
    }

    public String getUf() {
        return uf;
    }

    public void setUf(String uf) {
        this.uf = uf;
    }

    public String getIbge() {
        return ibge;
    }

    public void setIbge(String ibge) {
        this.ibge = ibge;
    }

    public String getGia() {
        return gia;
    }

    public void setGia(String gia) {
        this.gia = gia;
    }

    public String getDdd() {
        return ddd;
    }

    public void setDdd(String ddd) {
        this.ddd = ddd;
    }

    public String getSiafi() {
        return siafi;
    }

    public void setSiafi(String siafi) {
        this.siafi = siafi;
    }

    // Getters e Setters...

}
