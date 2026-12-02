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

## Arquitetura

O domínio `Produto` é separado da entidade JPA `ProdutoEntity`. O serviço utiliza portas de entrada e saída, e o adaptador de persistência faz o mapeamento entre o domínio e o banco.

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

### Teste de carga de compras

Com a aplicação em execução, cadastre um produto com pelo menos 200 unidades e confirme seu ID em `GET /produtos`. A classe `TesteCargaCompra` usa o ID **1** fixo na URL; se o produto tiver outro ID, ajuste a URL na classe antes de executá-la pela IDE.

O teste envia 200 compras de uma unidade, com até 20 requisições simultâneas. Ele considera HTTP 200 como sucesso e repete respostas HTTP 409, até um total de 20 tentativas. Produto inexistente, estoque insuficiente ou outras respostas diferentes de 200 são contabilizados como falhas. Exceções de comunicação são impressas, mas não entram no contador de falhas; após um minuto, o resumo também pode ser exibido antes de todas as requisições terminarem. Cada execução pode consumir até 200 unidades do estoque.

Após a separação da entidade de persistência, os produtos são armazenados na tabela `produtos`, com estoque na coluna `quantidade`. Dados da antiga tabela `produto` não são migrados automaticamente.