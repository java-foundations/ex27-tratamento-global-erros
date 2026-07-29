# Exercício 27 — Tratamento global de erros

## Objetivo

Criar tratamento global de erros com formato JSON padronizado.

## TODO

- Criar `GlobalExceptionHandler`.
- Criar `ErrorResponse`.
- Criar `ProductNotFoundException`.
- `ProductNotFoundException` deve devolver mensagem `Product not found`.
- O erro deve ter formato:
  - `message`;
  - `status`;
  - `timestamp`.
- Produto inexistente deve devolver HTTP 404.
- Request inválido deve devolver HTTP 400.

## Critérios avaliados pelos testes

- `GlobalExceptionHandler` tem `@ControllerAdvice`.
- `ErrorResponse` tem `message`, `status` e `timestamp`.
- `ProductNotFoundException` existe.
- Produto inexistente devolve 404 com JSON esperado.

## Como testar localmente

```bash
mvn test
```

## Como usar no GitHub

1. Criar repositório template com este conteúdo.
2. O formando cria um repositório a partir do template.
3. O formando resolve os `TODOs`.
4. O formando faz commit/push.
5. O GitHub Actions executa `mvn test`.
