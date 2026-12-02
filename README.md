# Mini E-commerce

API REST de estudo para cadastro e consulta de produtos, compras e controle de estoque, desenvolvida com Java e Spring Boot.

## Funcionalidades implementadas

- Cadastro, listagem e consulta de produtos por ID.
- Compra de produtos com baixa da quantidade em estoque.
- Validação da quantidade comprada e do estoque disponível.
- Tratamento de produto não encontrado com resposta HTTP 404.
- Controle de concorrência na compra com transação e bloqueio pessimista no banco de dados. A entidade também possui um campo de versão para controle otimista.
- Exemplos de estudo sobre threads, concorrência e locks no pacote `estudo`.
- Testes unitários das regras de remoção de estoque.

## Tecnologias

- Java 25
- Spring Boot 4.2.0, Spring Web e Spring Data JPA
- PostgreSQL 16
- Gradle Wrapper
- Docker Compose

## Como executar

**Pré-requisitos:** JDK 25, Docker e Docker Compose. O Gradle Wrapper baixa a distribuição configurada automaticamente.

1. Inicie o PostgreSQL:

   ```bash
   docker compose up -d
   ```

2. Inicie a aplicação:

   ```bash
   ./gradlew bootRun
   ```

   No Windows, use `.\gradlew.bat bootRun`.

A API utiliza a porta padrão `8080`. O banco é criado em `localhost:5432`, com nome `miniecommerce` e usuário e senha `admin`, conforme as configurações locais do projeto. Esses valores são apenas para desenvolvimento e devem ser alterados em outros ambientes.

## Endpoints

| Método | Rota | Descrição |
| --- | --- | --- |
| `GET` | `/produtos` | Lista os produtos. |
| `GET` | `/produtos/{id}` | Consulta um produto por ID. |
| `POST` | `/produtos` | Cadastra um produto. |
| `POST` | `/produtos/{id}/comprar` | Compra unidades de um produto e atualiza o estoque. |

### Cadastrar um produto

`POST /produtos`

```json
{
  "nome": "Camiseta",
  "preco": 29.99,
  "quantidadeEmEstoque": 10
}
```

### Comprar um produto

`POST /produtos/1/comprar`

```json
{
  "quantidade": 2
}
```

A quantidade deve ser maior que zero e não pode ultrapassar o estoque disponível. A resposta contém o produto com o estoque atualizado.

## Testes

Com o PostgreSQL iniciado, execute:

```bash
./gradlew test
```

No Windows, use `.\gradlew.bat test`. Os testes incluem a verificação do carregamento do contexto da aplicação e das regras de estoque.
docker exec -it miniecommerce-db psql -U admin -d miniecommerce -c "update produto set quantidade_em_estoque = 1000 where id = 1;"