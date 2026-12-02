# Sistema Básico de Triagem

Um sistema simples de triagem, feito em **Java** e executado pelo terminal, que classifica pacientes em três níveis de prioridade (**Alta**, **Média** e **Baixa**) a partir de quatro dados: idade, temperatura, saturação de O₂ e classificação de dor.

> ⚠️ **Aviso:** este projeto é apenas uma **simulação com regras fictícias**, criado para fins didáticos. Ele **não** deve ser usado em situações reais nem substitui a avaliação de profissionais de saúde.

---

## Entradas

O programa solicita os dados do paciente pelo terminal e valida cada um deles. Enquanto o valor for inválido, a pergunta é repetida.

| Campo | Descrição | Valores aceitos |
|---|---|---|
| Nome | Nome do paciente | Texto não vazio |
| Idade | Idade em anos | Inteiro de 1 a 120 |
| Temperatura | Temperatura corporal em °C | Número de 0 a 50 (aceita vírgula ou ponto, ex.: `36,5`) |
| Saturação de O₂ | Saturação em % | Inteiro de 1 a 100 |
| Dor | Classificação de dor | Inteiro de 0 a 10 |

---

## Regras de classificação

### 🔴 Alta Prioridade
Atendimento imediato na simulação.

O paciente é classificado como **Alta Prioridade** se apresentar **pelo menos uma** destas condições:

- Saturação de O₂ **menor ou igual a 89%**
- Temperatura **maior ou igual a 40 °C**
- Temperatura **menor que 34 °C**
- Dor **igual a 10**
- Idade **acima de 65 anos** e saturação **menor ou igual a 92%**

### 🟡 Média Prioridade
Atendimento prioritário, mas sem os critérios de alta prioridade.

Se nenhuma condição de alta prioridade for atendida, o paciente é classificado como **Média Prioridade** se apresentar **pelo menos uma** destas condições:

- Saturação **menor ou igual a 94%** (ou seja, entre 90% e 94%, já que valores até 89% são alta prioridade)
- Temperatura **a partir de 34 °C e abaixo de 35 °C**
- Temperatura **a partir de 38 °C** (até 39,9 °C, já que 40 °C ou mais é alta prioridade)
- Dor **entre 6 e 9**
- Idade **acima de 65 anos**

### 🟢 Baixa Prioridade
Atendimento sem urgência aparente na simulação.

O paciente é classificado como **Baixa Prioridade** quando **nenhuma** das condições anteriores for atendida, ou seja, quando **todas** as condições abaixo forem verdadeiras:

- Saturação **igual ou superior a 95%**
- Temperatura **a partir de 35 °C e abaixo de 38 °C**
- Dor **entre 0 e 5**
- Idade **até 65 anos**

---

## Ordem de avaliação

As regras são avaliadas em ordem de gravidade:

1. Se alguma condição de **Alta Prioridade** for atendida → **Alta Prioridade**
2. Senão, se alguma condição de **Média Prioridade** for atendida → **Média Prioridade**
3. Senão → **Baixa Prioridade**

Dessa forma, um paciente que atende critérios de mais de um nível sempre recebe o de **maior prioridade**, e qualquer valor válido de entrada resulta em uma classificação (não há lacunas entre as faixas).

### Resumo por faixa de temperatura

| Temperatura | Classificação por temperatura |
|---|---|
| Abaixo de 34 °C | 🔴 Alta |
| 34 °C a 34,9 °C | 🟡 Média |
| 35 °C a 37,9 °C | 🟢 Baixa |
| 38 °C a 39,9 °C | 🟡 Média |
| 40 °C ou mais | 🔴 Alta |

### Resumo por saturação de O₂

| Saturação | Classificação por saturação |
|---|---|
| 89% ou menos | 🔴 Alta |
| 90% a 94% | 🟡 Média |
| 95% ou mais | 🟢 Baixa |

---

## Exemplos de classificação

| Saturação | Temperatura | Dor | Idade | Resultado | Motivo |
|---|---|---|---|---|---|
| 97% | 36,5 °C | 2 | 30 | 🟢 Baixa | Nenhum critério de alerta atendido |
| 93% | 37,0 °C | 3 | 40 | 🟡 Média | Saturação entre 90% e 94% |
| 96% | 39,0 °C | 4 | 28 | 🟡 Média | Temperatura a partir de 38 °C |
| 97% | 34,5 °C | 2 | 30 | 🟡 Média | Temperatura entre 34 °C e 34,9 °C |
| 97% | 36,5 °C | 7 | 30 | 🟡 Média | Dor entre 6 e 9 |
| 97% | 36,5 °C | 2 | 70 | 🟡 Média | Idade acima de 65 anos |
| 98% | 36,6 °C | 10 | 35 | 🔴 Alta | Dor igual a 10 |
| 98% | 33,5 °C | 2 | 30 | 🔴 Alta | Temperatura abaixo de 34 °C |
| 88% | 36,8 °C | 1 | 25 | 🔴 Alta | Saturação menor ou igual a 89% |
| 91% | 37,5 °C | 4 | 70 | 🔴 Alta | Idade > 65 com saturação ≤ 92% |

---

## Como executar

Com o JDK instalado:

```bash
javac src/Main.java
java -cp src Main
```

Exemplo de saída:

```
================================================
NOME: Maria
IDADE: 70
TEMPERATURA: 36.5°C
saturação de O₂: 91%
CLASSIFICAÇÃO DE DOR: 4
PRIORIDADE: Alta Prioridade
================================================
```

---

## Licença

Projeto de uso livre para fins educacionais.
