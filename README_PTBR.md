# Projeto Java de Aluguel de Carros

## Sobre o Projeto
Este projeto foi desenvolvido como parte dos meus estudos em Java para praticar Programação Orientada a Objetos (POO), Interfaces, Injeção de Dependência e arquitetura em Camada de Serviço.

Ele simula um sistema de aluguel de carros onde o usuário informa o veículo, datas de retirada e devolução, valores por hora e por dia, e recebe uma fatura completa com impostos baseados nas regras brasileiras.

## Funcionalidades
- Cadastro do modelo do veículo
- Entrada de data e hora de retirada/devolução
- Cálculo da duração do aluguel
- Cobrança por hora (até 12 horas)
- Cobrança por dia (mais de 12 horas)
- Serviço de imposto brasileiro
- Geração de fatura:
  - Pagamento básico
  - Imposto
  - Pagamento total

## Tecnologias Utilizadas
- Java
- Programação Orientada a Objetos (POO)
- Interfaces
- Injeção de Dependência
- Service Layer Pattern
- Java Time API (`LocalDateTime`, `DateTimeFormatter`, `Duration`)

## Estrutura do Projeto
```bash
src/
 ┣ Application/
 ┃ ┗ Program.java
 ┣ model/
 ┃ ┣ entities/
 ┃ ┃ ┣ CarRental.java
 ┃ ┃ ┣ Vehicle.java
 ┃ ┃ ┗ Invoice.java
 ┃ ┗ services/
 ┃   ┣ RentalService.java
 ┃   ┣ TaxService.java
 ┃   ┗ BrazilTaxService.java
```

## Regras de Negócio
- Até 12 horas → cobrança por hora
- Mais de 12 horas → cobrança por dia
- Regras de imposto:
  - Valor ≤ 100.00 → 20%
  - Valor > 100.00 → 15%

## Objetivos de Aprendizado
Este projeto me ajudou a praticar:
- Relacionamento entre classes
- Composição
- Interfaces
- Organização de código
- Separação de responsabilidades

## Autor
Kayo Albuquerque
