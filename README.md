# API Flora — Avaliação Prática | 2º Ano

**Disciplina:** Desenvolvimento  
**Professor:** Diogo Martins Nascimento  
**Turma:** 2º Ano

---

## Sobre a Atividade

Esta avaliação prática propõe a análise, identificação e correção de bugs em uma API REST desenvolvida com **Spring Boot**. O sistema foi entregue com erros propositais e o aluno deve restaurar seu funcionamento completo.

O cenário simula um problema real: a empresa **Flora** (grupo JBS) está desenvolvendo uma API para cadastro e consulta de investidores interessados em aplicações financeiras. O código foi entregue com defeitos de implementação e você foi contratado para corrigi-los.

---

## Objetivos de Aprendizagem

Ao concluir esta atividade, o aluno será capaz de:

- Identificar bugs em aplicações Spring Boot
- Corrigir erros em APIs REST
- Trabalhar com as camadas: `Controller`, `Service`, `Repository` e `Entity`
- Implementar e compreender os métodos `GET` e `POST`
- Explicar tecnicamente os erros encontrados

---

## 🏗️ Estrutura do Projeto

```
java/com/flora/investment
├── config/
│   └── GlobalExceptionHandler.java       # Tratamento global de exceções
├── controller/
│   └── InvestorController.java           # Endpoints REST
├── dto/
│   ├── input/                            # DTOs de entrada (service)
│   ├── output/                           # DTOs de saída (resposta)
│   ├── query/                            # DTOs de consulta
│   └── request/                          # DTOs de request
├── infrastructure/
│   ├── entities/
│   │   └── InvestorEntity.java           # Entidade JPA
│   ├── exceptions/
│   │   ├── ConflictException.java        # Exceção de conflito (409)
│   │   ├── InvestmentException.java      # Exceção base do domínio
│   │   └── NotFoundException.java        # Exceção de não encontrado (404)
│   ├── repositories/
│   │   └── InvestorRepository.java       # Interface Spring Data JPA
│   └── specifications/
│       └── InvestorSpecification.java    # Filtros dinâmicos de consulta
└── service/
    └── InvestorService.java              # Regras de negócio
```

---

## 🔗 Endpoints Esperados

| Método | Endpoint | Função |
|--------|----------|--------|
| `GET` | `/investidores` | Listar e filtrar entre todos os investidores |
| `GET` | `/investidores{id}` | Procura um investidor |
| `POST` | `/investidores` | Cadastrar um novo investidor |
| `DELETE` | `/investidores` | Exclui um investidor |
| `PATCH` | `/investidores/{id}/investir/{value}` | Adiciona determinado valor ao investimento de um usuário |
| `PATCH` | `/investidores/{id}/retirar/{value}` | Retira determinado valor do investimento de um usuário |

---

## 🛠️ Tecnologias

- Java 21
- Spring Boot
- Maven
- Spring Web
- Spring Data JPA
- Flyway
- Docker
- Banco de dados: **MySQL**

---

## Como executar o projeto:

1. Copie o conteúdo do arquivo .env.example para o arquivo .env, ambos devem estar na raíz da aplicação

2. No terminal, dentro da pasta raíz execute o comando:
```
docker compose up -d
```

3. Execute a aplicação Spring Boot:
```
./mvnw spring-boot:run
```

4. Sua aplicação iniciou, acesse-a em http://localhost:{PORT} com a especificação da rota que deseja usar