# Sistema Básico de Triagem

Um sistema simples de triagem que classifica pacientes em três níveis de prioridade (**vermelho**, **amarelo** e **verde**) a partir de quatro dados: saturação de O₂, temperatura, nível de dor e idade.

> ⚠️ **Aviso:** este projeto é apenas uma **simulação com regras fictícias**, criado para fins didáticos. Ele **não** deve ser usado em situações reais nem substitui a avaliação de profissionais de saúde.

---

## Entradas

| Campo | Descrição | Faixa / Unidade |
|---|---|---|
| `saturacao` | Saturação de O₂ | % |
| `temperatura` | Temperatura corporal | °C |
| `dor` | Nível de dor informado | 0 a 10 |
| `idade` | Idade do paciente | anos |

---

## Regras de classificação

### 🔴 VERMELHO — Alta prioridade
Atendimento imediato na simulação.

O paciente é classificado como **VERMELHO** se apresentar **pelo menos uma** destas condições:

- Saturação de O₂ **menor ou igual a 89%**
- Temperatura **maior ou igual a 40 °C**
- Dor **igual a 10**
- Idade **acima de 65 anos** e saturação **menor ou igual a 92%**

### 🟡 AMARELO — Prioridade intermediária
Atendimento prioritário, mas sem os critérios de alta prioridade.

O paciente é classificado como **AMARELO** se apresentar **pelo menos uma** destas condições:

- Saturação **entre 90% e 94%**
- Temperatura **entre 38 °C e 39,9 °C**
- Dor **entre 6 e 9**
- Idade **acima de 65 anos**

### 🟢 VERDE — Baixa prioridade
Atendimento sem urgência aparente na simulação.

O paciente é classificado como **VERDE** quando **todas** as condições abaixo forem atendidas:

- Saturação **igual ou superior a 95%**
- Temperatura **entre 35 °C e 37,9 °C**
- Dor **entre 0 e 5**
- Idade **até 65 anos**

---

## Ordem de avaliação

As regras são avaliadas em ordem de gravidade:

1. Se alguma condição **VERMELHA** for atendida → **VERMELHO**
2. Senão, se alguma condição **AMARELA** for atendida → **AMARELO**
3. Senão, se **todas** as condições **VERDES** forem atendidas → **VERDE**

Dessa forma, um paciente que atende critérios de mais de uma cor sempre recebe a de **maior prioridade**.

## Exemplos de classificação

| Saturação | Temperatura | Dor | Idade | Resultado | Motivo |
|---|---|---|---|---|---|
| 97% | 36,5 °C | 2 | 30 | 🟢 VERDE | Todos os critérios verdes atendidos |
| 93% | 37,0 °C | 3 | 40 | 🟡 AMARELO | Saturação entre 90% e 94% |
| 96% | 39,0 °C | 4 | 28 | 🟡 AMARELO | Temperatura entre 38 °C e 39,9 °C |
| 98% | 36,6 °C | 10 | 35 | 🔴 VERMELHO | Dor igual a 10 |
| 91% | 37,5 °C | 4 | 70 | 🔴 VERMELHO | Idade > 65 com saturação ≤ 92% |
| 97% | 36,5 °C | 2 | 70 | 🟡 AMARELO | Idade acima de 65 anos |

---



## Licença

Projeto de uso livre para fins educacionais.
