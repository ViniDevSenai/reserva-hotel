# Exercício 6 — Sistema de Reserva de Hotel

Sistema de console em **Java 17+** que simula uma reserva de hotel:
busca por cidade/datas/hóspedes → lista de quartos → cálculo com desconto → pagamento → reserva e confirmação por e-mail.

## Como executar

```bash
mkdir out && javac -encoding UTF-8 -d out src/hotel/*.java && java -cp out hotel.Main
```

Cidades de teste: Belo Horizonte e São Paulo.

---

## 1 — Diagrama de Objetos com Cardinalidades

| Objeto | Relacionamento | Objeto | Cardinalidade |
|---|---|---|---|
| Hóspede | realiza | Reserva | 1:N |
| Reserva | possui | Quarto | N:1 |
| Hotel | possui | Quarto | 1:N |
| Reserva | é paga por | Pagamento | 1:1 |
| Reserva | gera | Confirmação (e-mail) | 1:1 |
| Hotel | localiza-se em | Cidade | N:1 |

```mermaid
erDiagram
    HOSPEDE ||--o{ RESERVA     : realiza
    RESERVA }o--|| QUARTO      : possui
    HOTEL   ||--|{ QUARTO      : possui
    RESERVA ||--|| PAGAMENTO   : "é paga por"
    RESERVA ||--|| CONFIRMACAO : gera
    HOTEL   }o--|| CIDADE      : "localiza-se em"
```

## 2 — Regras de Negócio

- **RN01** — A busca exige cidade, data de check-in, data de check-out e quantidade de hóspedes.
- **RN02** — O check-out deve ser posterior ao check-in; a quantidade de hóspedes deve ser maior que zero.
- **RN03** — Só são listados quartos da cidade informada, com capacidade suficiente e sem reserva no período.
- **RN04** — Sem quartos disponíveis: exibir "Nenhum quarto disponível."
- **RN05** — O valor total da hospedagem = número de diárias × valor da diária.
- **RN06** — Reserva com **mais de 5 diárias** recebe **10% de desconto**.
- **RN07** — Pagamento recusado: exibir "Pagamento recusado." e a reserva não é gerada.
- **RN08** — Pagamento aprovado: gerar reserva, registrar hospedagem, enviar confirmação por e-mail e exibir "Reserva confirmada."
- **RN09** — Um quarto não pode ter duas reservas com períodos sobrepostos.
- **RN10** — Cada reserva possui código único.

## 3 — Requisitos Funcionais

- **RF01** — Permitir informar cidade, check-in, check-out e quantidade de hóspedes.
- **RF02** — Pesquisar quartos disponíveis conforme os critérios.
- **RF03** — Informar quando não houver quartos disponíveis.
- **RF04** — Apresentar a lista de quartos (hotel, número, capacidade e diária).
- **RF05** — Permitir escolher um quarto.
- **RF06** — Calcular o valor total da hospedagem.
- **RF07** — Aplicar desconto de 10% para mais de 5 diárias.
- **RF08** — Permitir escolher a forma de pagamento.
- **RF09** — Validar o pagamento e informar quando for recusado.
- **RF10** — Gerar a reserva e registrar a hospedagem.
- **RF11** — Enviar confirmação por e-mail.
- **RF12** — Exibir "Reserva confirmada."

## 4 — Requisitos Não Funcionais

- **RNF01** — **Segurança:** dados de pagamento tratados de forma segura, sem armazenar número de cartão; comunicação via HTTPS.
- **RNF02** — **Desempenho:** busca de quartos em até 3 segundos.
- **RNF03** — **Usabilidade:** interface simples, com validação de datas e mensagens claras.
- **RNF04** — **Disponibilidade:** operação 24h por dia, com meta de 99,5% de disponibilidade.
- **RNF05** — **Confiabilidade:** evitar reservas duplicadas (overbooking) para o mesmo quarto e período.
- **RNF06** — **Portabilidade:** executável em qualquer SO com Java 17 ou superior.
- **RNF07** — **Manutenibilidade:** código orientado a objetos, com classes separadas por responsabilidade.
- **RNF08** — **Escalabilidade:** suportar vários usuários pesquisando e reservando simultaneamente.
