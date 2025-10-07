# 🧭 API de Consulta de CEP

Projeto desenvolvido em **Java Spring Boot** para realizar consultas de endereços através de um CEP, consumindo a API pública [ViaCEP](https://viacep.com.br).

---

## 🚀 Tecnologias Utilizadas

- **Java 21**
- **Spring Boot 3.5.6**
- **Spring Web**
- **Maven**
- **Swagger OpenAPI (para documentação)**
- **Lombok (opcional para reduzir boilerplate de código)**

---

## 📂 Estrutura do Projeto

src/
└── main/
├── java/com/ApiCep/demo/
│ ├── controller/
│ │ └── ConsultaCepController.java # Controlador principal da API
│ ├── dto/
│ │ └── CepResultDto.java # DTO que transporta os dados do CEP
│ └── DemoApplication.java # Classe principal do Spring Boot
└── resources/
└── application.properties

yaml
Copiar código

---

## ⚙️ Configuração e Execução

### 1️⃣ Clonar o repositório:

git clone https://github.com/SEU_USUARIO/ApiCep.git
2️⃣ Acessar o diretório do projeto:
bash

3️⃣ Rodar o projeto:

mvn spring-boot:run
4️⃣ Acessar a aplicação:
Servidor padrão: http://localhost:8080

🔍 Endpoint Principal
GET /api/cep/{cep}
Descrição: Retorna os dados completos de endereço a partir de um CEP válido.

Exemplo de Requisição:

bash
Copiar código
GET http://localhost:8080/api/cep/01001000
Exemplo de Resposta:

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
🧾 Documentação da API (Swagger)
Após iniciar o projeto, acesse:

👉 http://localhost:8080/swagger-ui.html

Lá você pode:

Visualizar todos os endpoints disponíveis.

Testar requisições diretamente no navegador.

Ver exemplos de resposta e status codes.

📘 Classe Principal (DemoApplication.java)

@SpringBootApplication
public class DemoApplication {
    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }
}
🧠 Conceitos Aplicados
DTO (Data Transfer Object) para transportar dados entre camadas.

Controller REST para gerenciar as rotas da aplicação.

Consumo de API externa (ViaCEP) utilizando RestTemplate ou WebClient.

Documentação automatizada com Swagger/OpenAPI.

📄 Licença
Este projeto é de uso livre para fins educacionais e pessoais.
Criado com ❤️ por César Henrique.

🔗 Contato
💼 LinkedIn

💻 GitHub