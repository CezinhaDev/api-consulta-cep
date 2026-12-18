# API de Consulta de CEP

Projeto em Java com Spring Boot que consulta endereços a partir de um CEP, consumindo a API pública [ViaCEP](https://viacep.com.br) com `RestTemplate`, e documenta o endpoint com Swagger/OpenAPI (springdoc).

## Tecnologias

- Java 21
- Spring Boot 3.5.6
- Spring Web
- springdoc-openapi 2.8.13 (Swagger UI)
- Maven (com Maven Wrapper)

Não há banco de dados neste projeto; é necessária conexão com a internet para consultar o ViaCEP.

## Pré-requisitos

- JDK 21

## Como rodar

```bash
git clone https://github.com/CezinhaDev/api-consulta-cep.git
cd api-consulta-cep
./mvnw spring-boot:run
```

A API sobe, por padrão, em `http://localhost:8080`. A documentação Swagger UI gerada pelo springdoc fica disponível no caminho padrão da dependência (`/swagger-ui/index.html`).

## Endpoint

| Método | Endpoint | Descrição |
| --- | --- | --- |
| GET | `/consulta-cep/{cep}` | Retorna os dados de endereço do CEP informado |

Exemplo:

```bash
curl http://localhost:8080/consulta-cep/01001000
```

Resposta (campos do `CepResultDto`):

```json
{
  "cep": "01001-000",
  "logradouro": "Praça da Sé",
  "complemento": "lado ímpar",
  "bairro": "Sé",
  "localidade": "São Paulo",
  "uf": "SP",
  "ibge": "3550308",
  "gia": "1004",
  "ddd": "11",
  "siafi": "7107"
}
```

## Conceitos aplicados

- DTO (`CepResultDto`) para transportar os dados retornados pela API externa
- Controller REST com anotações do OpenAPI (`@Tag`, `@Operation`, `@Schema`)
- Consumo de API externa (ViaCEP) com `RestTemplate`

## Autor

César Henrique — [GitHub](https://github.com/CezinhaDev)
