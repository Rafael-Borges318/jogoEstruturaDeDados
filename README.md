# Jogo de Tabuleiro Estratégico — ULBRA / Estrutura de Dados

Projeto Java orientado a objetos executado via terminal, simulando um jogo de gestão imobiliária. Desenvolvido para a disciplina de Estrutura de Dados da ULBRA.

---

## Estruturas de Dados Implementadas

Todas as estruturas foram implementadas manualmente, sem uso de classes da API Java (`java.util.LinkedList`, `java.util.Stack`, `Queue`, `ArrayDeque`).

### Lista Duplamente Ligada Circular — Tabuleiro

```
HEAD <-> nó1 <-> nó2 <-> ... <-> nóN <-> (volta para HEAD)
```

Cada nó é um `CasaNode` com ponteiros `next` e `prev`. A movimentação para frente usa `next`; cartas de retrocesso percorrem obrigatoriamente `prev`. A lista é circular: `last.next` aponta para `head` e `head.prev` aponta para `last`.

### Pilha Manual — Baralho de Cartas

Implementada em `Pilha<T>` com array dinâmico. Operações: `push()`, `pop()`, `peek()`, `isEmpty()`. Quando o baralho esvazia, as cartas são recriadas, embaralhadas e a pilha é reconstruída.

### Fila com Capacidade Máxima — Histórico de Rodadas

Implementada em `Fila<T>` com array circular. Ao atingir a capacidade configurada, o registro mais antigo é descartado automaticamente para dar espaço ao novo.

### Fila Encadeada — Prisão

Implementada em `FilaPrisao` com lista encadeada simples. Suporta remoção de jogador específico (quando consegue sair da prisão) sem desorganizar a ordem dos demais.

---

## Como Executar

### Pré-requisito

É necessário ter Java instalado. O projeto usa o JDK embutido do IntelliJ IDEA, que já está configurado no `compilar.bat`.

### Rodar o jogo

1. Abra a pasta do projeto
2. Dê duplo clique em **`compilar.bat`**
3. O projeto compila e o jogo inicia automaticamente no terminal

### Alternativa (linha de comando)

```bat
rem Compilar
javac -encoding UTF-8 -d bin src\model\*.java src\estrutura\*.java src\service\*.java src\util\*.java src\main\*.java

rem Executar
java -cp bin main.Main
```

---

## Estrutura de Pacotes

```
src/
├── model/
│   ├── TipoJogador.java      enum com os 4 personagens
│   ├── TipoCasa.java         enum com os 7 tipos de casa
│   ├── TipoCarta.java        enum POSITIVA / NEGATIVA
│   ├── AcaoCarta.java        enum com as 8 ações possíveis de carta
│   ├── Imovel.java           dados do imóvel e cálculo de aluguel
│   ├── Casa.java             casa do tabuleiro (tipo + imóvel opcional)
│   ├── Jogador.java          dados do jogador, patrimônio e falência
│   └── Carta.java            carta de Sorte/Revés
│
├── estrutura/
│   ├── CasaNode.java                       nó com ponteiros next e prev
│   ├── ListaDuplamenteLigadaCircular.java  tabuleiro circular manual
│   ├── Pilha.java                          pilha genérica manual
│   ├── Fila.java                           fila circular com descarte automático
│   └── FilaPrisao.java                     fila encadeada exclusiva da prisão
│
├── service/
│   ├── Baralho.java          gerencia o deck usando a Pilha
│   ├── Historico.java        registra rodadas usando a Fila
│   ├── Tabuleiro.java        constrói e navega a lista circular
│   ├── PrisaoManager.java    controla entrada e saída da prisão
│   └── GameService.java      fluxo completo do jogo
│
├── util/
│   ├── Entrada.java          leitura segura via Scanner
│   └── Impressao.java        formatação de cabeçalhos no terminal
│
└── main/
    └── Main.java             ponto de entrada
```

---

## Fluxo do Jogo

### 1. Configuração Pré-Jogo

**Imóveis** (mín. 10 / máx. 40): cadastre nome, valor de compra e aluguel base.

**Jogadores** (mín. 2 / máx. 6): cada jogador escolhe um personagem.

**Configurações gerais** (todos com valores padrão):

| Parâmetro | Padrão |
|---|---|
| Saldo inicial | R$ 1.500 |
| Salário (INÍCIO) | R$ 200 |
| Máximo de rodadas | 50 |
| Valor da fiança | R$ 150 |
| Tamanho do histórico | 20 registros |

---

### 2. Personagens e Habilidades

| Personagem | Habilidade |
|---|---|
| ESPECULADOR | Recebe +20% de salário; paga +10% de imposto |
| NEGOCIANTE | Paga 10% menos de aluguel em imóveis alheios |
| ADVOGADO | Pode sair da prisão de graça uma única vez |
| CONSTRUTOR | Seus imóveis cobram +15% de aluguel dos visitantes |

---

### 3. Casas do Tabuleiro

| Casa | Efeito |
|---|---|
| INÍCIO | Recebe salário ao passar por cima. Retrocesso não paga. |
| IMÓVEL sem dono | Opção de comprar pelo valor de tabela. |
| IMÓVEL com dono | Paga aluguel. Demanda sobe 0,1× por visita (máx. 2×). |
| IMÓVEL próprio | Nada acontece. |
| IMPOSTO | Paga 5% do patrimônio total (saldo + valor dos imóveis). |
| RESTITUIÇÃO | Recebe 10% do salário. |
| PRISÃO | Fica preso; escolhe como sair no próximo turno. |
| LEILÃO | Imóvel sem dono sorteado; todos fazem lance (mín. 50% do valor). |
| SORTE/REVÉS | Compra carta do baralho embaralhado. |

---

### 4. Cartas de Sorte/Revés

O baralho tem 14 cartas (7 positivas, 7 negativas). Ao esvaziar, é recriado e embaralhado automaticamente.

**Positivas:** receber dinheiro, avançar casas, ir ao INÍCIO, receber de todos os jogadores.

**Negativas:** pagar dinheiro, voltar casas *(percorre `prev`)*, ir para a prisão, pagar a todos os jogadores.

> **Detalhe técnico:** cartas de retrocesso navegam obrigatoriamente pelo ponteiro `prev` da lista circular. Cruzar o INÍCIO no retrocesso **não** concede salário.

---

### 5. Prisão

Ao ser preso, o jogador entra na fila da prisão. A cada turno escolhe:

1. **Pagar a fiança** — sai imediatamente
2. **Tentar dados iguais** — sai de graça se os dados forem iguais
3. **Saída gratuita** *(somente ADVOGADO, uma vez por partida)*

Após 3 tentativas fracassadas, o jogador sai automaticamente sem custo.

---

### 6. Falência

Quando `saldo < 0` e o jogador não possui imóveis, ele é eliminado. Suas propriedades voltam ao banco.

---

### 7. Fim da Partida

O jogo termina quando:
- Restar apenas 1 jogador (os demais faliram) — vencedor declarado
- O limite de rodadas for atingido — vence quem tiver maior patrimônio

**Relatório final exibido:**
1. Ranking por patrimônio
2. Voltas completas por jogador
3. Imóvel que mais gerou aluguel na partida
4. Histórico das últimas rodadas

---

## Decisões de Projeto

- **Sem bibliotecas externas** — Java puro, apenas `java.util.Random`, `java.util.Scanner` e `java.util.List` (apenas para listas de suporte fora das estruturas avaliadas).
- **Separação de responsabilidades** — cada pacote tem uma única finalidade; `GameService` orquestra sem conhecer os detalhes internos das estruturas.
- **Comentários nas estruturas** — cada classe em `estrutura/` contém bloco explicando a implementação para fins didáticos.
