# post-service

Microsserviço responsável pela API REST de posts do **AlgaPosts**. Recebe publicações de texto, persiste os dados em banco H2, envia o conteúdo para processamento assíncrono via RabbitMQ e atualiza o post quando o resultado é retornado.

## Responsabilidades

- Expor endpoints REST para criação e consulta de posts
- Gerar identificadores UUID para cada post
- Persistir posts e resultados de processamento no H2
- Publicar novos posts na fila de processamento
- Consumir resultados processados e vinculá-los ao post original

## Tecnologias

- Java 21
- Spring Boot 3.5
- Spring Web
- Spring Data JPA
- H2 Database
- Spring AMQP (RabbitMQ)
- Lombok
- Bean Validation

## Porta

`8080`

## Endpoints

### `POST /api/posts`

Cria um novo post, envia para a fila de processamento e retorna `201 Created`.

**Request body:**

```json
{
  "title": "string",
  "body": "string",
  "author": "string"
}
```

**Response (`PostOutput`):**

```json
{
  "id": "uuid",
  "title": "string",
  "body": "string",
  "author": "string"
}
```

`wordCount` e `calculatedValue` são omitidos até o processamento assíncrono ser concluído.

### `GET /api/posts/{postId}`

Retorna os detalhes de um post.

- `200 OK` — post encontrado
- `404 Not Found` — post inexistente

### `GET /api/posts?page=0&size=10`

Lista posts com paginação.

**Response:**

```json
{
  "page": 0,
  "size": 10,
  "totalElements": 45,
  "totalPages": 5,
  "content": [
    {
      "id": "uuid",
      "title": "string",
      "summary": "string",
      "author": "string"
    }
  ]
}
```

O campo `summary` contém as **3 primeiras linhas** do `body`.

## Validações

| Campo | Regra |
|-------|-------|
| `title` | Obrigatório, não vazio |
| `body` | Obrigatório, não vazio |
| `author` | Obrigatório, não vazio |
| `id` | UUID único, gerado automaticamente |

## Mensageria

### Publica em

`text-processor-service.post-processing.v1.q`

```json
{
  "postId": "uuid",
  "postBody": "string"
}
```

### Consome de

`post-service.post-processing-result.v1.q`

```json
{
  "postId": "uuid",
  "wordCount": 123,
  "calculatedValue": 12.3
}
```

Filas e DLQs são declaradas via Java (`RabbitMqConfig`).

## Configuração

Principais propriedades em `src/main/resources/application.properties`:

```properties
server.port=8080
spring.rabbitmq.host=localhost
spring.rabbitmq.port=5672
spring.rabbitmq.username=rabbitmq
spring.rabbitmq.password=rabbitmq
spring.datasource.url=jdbc:h2:mem:algaposts
```

## Executando localmente

Pré-requisito: RabbitMQ em execução (veja o README do repositório raiz).

```bash
./gradlew bootRun
```

## Testes

```bash
./gradlew test
```

## Estrutura de pacotes

```text
com.eskcti.post_service
├── api/
│   ├── controller/     # REST endpoints
│   ├── exception/      # Tratamento de erros
│   └── model/          # DTOs de entrada e saída
├── domain/             # Entidade JPA e repositório
├── messaging/          # Filas, producer e consumer
└── service/            # Regras de negócio
```

## Repositório pai

Este projeto é um submódulo do monorepo [alga-posts](https://github.com/eskokado/alga-posts).
