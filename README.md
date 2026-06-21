# Biblioteca Digital API

API REST para organizar livros, autores, categorias, usuários e empréstimos.

## Tecnologias

- Java 17, Spring Boot 3.5 e Maven
- Spring Web, Spring Data JPA e Bean Validation
- H2 Database

## Funcionalidades

- Cadastro e listagem de autores, categorias e usuários
- Cadastro e pesquisa de livros
- Listagem de livros disponíveis ou emprestados
- Filtros por autor e categoria
- Realização e devolução de empréstimos
- Bloqueio de empréstimo para livro indisponível

## Estrutura

```text
src/main/java/br/com/bibliotecadigital/
├── controller/
├── dto/
├── exception/
├── model/
├── repository/
└── service/
```

## Execução

```bash
mvn spring-boot:run
```

A API usa `http://localhost:8084` e carrega dados iniciais no H2.

## Rotas

| Método | Rota | Descrição |
|---|---|---|
| POST/GET | `/autores` | Cadastra ou lista autores |
| POST/GET | `/categorias` | Cadastra ou lista categorias |
| POST/GET | `/usuarios` | Cadastra ou lista usuários |
| POST/GET | `/livros` | Cadastra ou pesquisa livros |
| POST | `/emprestimos` | Realiza um empréstimo |
| PATCH | `/emprestimos/{id}/devolucao` | Devolve um livro |
| GET | `/emprestimos/ativos` | Lista empréstimos ativos |

```bash
curl "http://localhost:8084/livros?disponivel=true"
curl "http://localhost:8084/livros?autorId=1"
curl "http://localhost:8084/livros?categoriaId=3"
curl "http://localhost:8084/livros?disponivel=true&autorId=1&categoriaId=1"
```

## Exemplos JSON

Autor ou categoria:

```json
{
  "nome": "Literatura brasileira"
}
```

Usuário:

```json
{
  "nome": "Fernanda Reis",
  "email": "fernanda@example.com"
}
```

Cadastro de livro:

```json
{
  "titulo": "Memórias Póstumas de Brás Cubas",
  "anoPublicacao": 1881,
  "isbn": "9780000000001",
  "autorId": 1,
  "categoriaId": 1
}
```

Empréstimo:

```json
{
  "livroId": 1,
  "usuarioId": 2
}
```

## Testes

```bash
mvn clean test
```
