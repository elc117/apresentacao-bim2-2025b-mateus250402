# Gerador de Cards de Conquistas

Esta atividade gera **cards em SVG** para conquistas de alunos a partir de um arquivo CSV (`conquistas.csv`). Cada card é gerado de forma **personalizada**, com cores, gradientes e ícones, baseado nas informações do CSV.

---

## O que mudou em relação ao código anterior

1. **Adição do campo "tipo"** no CSV e na classe `Achievement`.
    - Antes: cada Achievement tinha apenas nome, título e razão.
    - Agora: temos também `tipo` (ouro, prata, bronze, default) para definir cores do card.

      | Nome  | Título             | Razão                    | Tipo |
      |-------|--------------------|--------------------------|------|
      | Alice | Mestre das Classes | Criou mais de 10 classes | gold |

2. **Geração dinâmica de cores por tipo**
    - Cards de "ouro", "prata" e "bronze" possuem cores de fundo e de destaque específicas.
    - Caso o tipo seja `default`, cores padrão são aplicadas.

3. **Compatibilidade com ícones**
    - Suporte para arquivos SVG e PNG, codificados em Base64 diretamente no SVG.

4. **CsvReader**
    - Alteração no método de `CscReader` para ler 4 colunas.

5. **SvgTemplate**
   - Nova função para cirar cards com as cores dos tipos

---

## Pontos mais fáceis

- Alteração do arquivo `conquistas.csv`.
- Renderização do SVG com novas cores.

## Pontos mais desafiadores

- Inserção do ícone.
- Manter padrão de Orientação a Objetos.

---

## Exemplo de execução


| Default | Bronze | Silver | Gold |
|---------|--------|--------|------|
| ![default](img/default.png) | ![bronze](img/bronze.png) | ![silver](img/silver.png) | ![gold](img/gold.png) |


---

## Diagrama de classes

![diagrama de classes](img/diagram.png)

Para visualizar em PDF [Clique aqui](pdf/diagram.pdf)


## Fontes

- ChatGPT Modo de Estudo