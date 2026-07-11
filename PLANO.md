# Plano De Implementação - Calculadora De Frete

## Summary
Criar uma aplicação full stack simples para cálculo de frete, com backend em Java 25 usando Spring Boot, MVC e Swagger/OpenAPI, e frontend em Angular com formulário para consultar a API.

A API terá o endpoint `POST /shipping/calculate`, receberá distância, peso e tipo de frete, calculará o valor conforme a regra do tipo selecionado e retornará o preço total.

## Backend
- Criar projeto Spring Boot com Java 25, usando arquitetura MVC:
  - `controller` para expor o endpoint REST.
  - `service` para concentrar a lógica de cálculo.
  - `dto` para request e response.
  - `enums` para `ShippingType`.
  - `exception` para erros de validação ou tipo inválido.
- Implementar endpoint `POST /shipping/calculate`.
- Implementar enum `ShippingType` com regras para `STANDARD`, `EXPRESS` e `OVERNIGHT`.
- Usar `BigDecimal` para representar o preço final e retornar com duas casas decimais.
- Validar entrada: distância, peso e tipo de frete obrigatórios; distância e peso maiores que zero.
- Configurar Swagger/OpenAPI com SpringDoc.
- Habilitar CORS para `http://localhost:4200`.

## Frontend
- Criar aplicação Angular com formulário simples para cálculo de frete.
- Campos:
  - Distância.
  - Peso.
  - Tipo de frete.
  - Botão para calcular.
  - Área de resultado.
- Criar service Angular para chamar `POST http://localhost:8080/shipping/calculate`.
- Validar os campos no frontend e exibir mensagens simples de erro.

## Test Plan
- Testar backend com unit tests para cada regra de cálculo.
- Testar controller com request válido e response esperado.
- Testar validações para distância inválida, peso inválido e tipo de frete ausente.
- Testar manualmente pelo Swagger.
- Testar manualmente pelo Angular.

## Assumptions
- Backend e frontend ficam em diretórios separados: `backend/` e `frontend/`.
- Backend roda em `http://localhost:8080`.
- Frontend roda em `http://localhost:4200`.
- A lógica de cálculo fica fora do controller.
