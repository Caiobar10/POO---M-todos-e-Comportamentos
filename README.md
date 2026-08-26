# POO — Métodos e Comportamentos

Projeto da disciplina de **Object-Oriented Programming** (FIAP — 2CCPB-2026).
Evolução do projeto da aula passada: os objetos deixam de ser apenas "caixas de atributos" e
passam a ter **comportamento**, com **regras de negócio** que impedem o estado de ficar inconsistente.

## Objetos do projeto

| Classe | O que representa no mundo real |
|---|---|
| `Caneca` | Uma caneca de verdade: tem capacidade, enche, esvazia quando alguém bebe e suja com o uso. |
| `PranchaDeSurf` | Uma prancha de surf: precisa de parafina para ser usada, entra e sai da água, desgasta a cada onda e pode ser reparada. |

## Estrutura

```
.
├── README.md
├── src
│   ├── Caneca.java
│   ├── PranchaDeSurf.java
│   └── Main.java
└── uml
    └── diagrama-classes.md
```

---

## Classe `Caneca`

**Atributos (privados):** `modelo`, `cor`, `capacidadeMl`, `conteudoMl`, `limpa`.

| Método | O que faz | Regra de negócio |
|---|---|---|
| `encher(int ml)` | Adiciona líquido | Só aceita valor positivo, só enche se estiver limpa e **nunca transborda** (`conteudo + ml <= capacidade`) |
| `beber(int ml)` | Remove líquido e suja a caneca | Só aceita valor positivo e **nunca deixa o conteúdo negativo** |
| `lavar()` | Deixa a caneca limpa | Só lava se estiver **vazia** e ainda suja |
| `exibirStatus()` | Mostra o estado atual | — |

### Como usar

```java
Caneca caneca = new Caneca("Termica FIAP", "Preta", 350);

caneca.encher(200);   // [OK]    conteudo = 200ml
caneca.beber(50);     // [OK]    conteudo = 150ml, caneca fica suja
caneca.encher(500);   // [REGRA] bloqueado: passaria da capacidade
caneca.lavar();       // [REGRA] bloqueado: ainda tem líquido dentro
caneca.exibirStatus();
```

---

## Classe `PranchaDeSurf`

**Atributos (privados):** `modelo`, `tamanhoPes`, `quilhas`, `parafinada`, `naAgua`, `integridade` (0 a 100).

| Método | O que faz | Regra de negócio |
|---|---|---|
| `passarParafina()` | Marca a prancha como parafinada | Não pode dentro da água nem se já estiver parafinada |
| `entrarNaAgua()` | Coloca a prancha na água | Exige parafina, `integridade >= 30` e não estar já na água |
| `pegarOnda(double alturaMetros)` | Desgasta a prancha (3% por metro de onda) | Só na água, onda entre 0.5m e 10m, e a **integridade nunca fica abaixo de 0** |
| `sairDaAgua()` | Volta para a areia (a parafina sai com o uso) | Só se estiver na água |
| `reparar(int pontos)` | Recupera integridade | Só fora da água, pontos positivos e a **integridade nunca passa de 100** |
| `exibirStatus()` | Mostra o estado atual | — |

O **construtor** também protege o estado: tamanho fora de 4–12 pés ou quantidade de quilhas fora de 1–5
são corrigidos para valores padrão, então nunca nasce um objeto inválido.

### Como usar

```java
PranchaDeSurf prancha = new PranchaDeSurf("Fish Rip Curl", 6.2, 3);

prancha.entrarNaAgua();   // [REGRA] bloqueado: sem parafina
prancha.passarParafina(); // [OK]
prancha.entrarNaAgua();   // [OK]
prancha.pegarOnda(2.5);   // [OK]    integridade 100 -> 92
prancha.reparar(20);      // [REGRA] bloqueado: está na água
prancha.sairDaAgua();     // [OK]
prancha.reparar(60);      // [OK]    integridade limitada a 100
```

---

## Como rodar

Na pasta `src`:

```bash
javac *.java
java Main
```

O `Main` testa os dois objetos com **valores válidos e inválidos**. Toda chamada bloqueada
imprime uma mensagem começando com `[REGRA]`, provando que o estado foi protegido.

Saída resumida:

```
[OK]    Caneca cheia com +200ml. Conteudo atual: 200ml.
[REGRA] Nao cabe 500ml. Espaco livre: 150ml.
[REGRA] Sem parafina o pe escorrega. Parafine antes de entrar.
[OK]    Dropou uma onda de 2.5m. Desgaste: -8%. Integridade: 92%.
```

## Diagrama UML

Está em [`uml/diagrama-classes.md`](uml/diagrama-classes.md) (Mermaid, renderiza direto no GitHub, e versão PlantUML).

## Conceitos de POO aplicados

- **Encapsulamento:** todos os atributos são `private`; o mundo externo só altera o estado pelos métodos.
- **Comportamento:** os métodos representam ações reais do objeto (encher, beber, pegar onda).
- **Consistência de estado:** validações com `if` antes de qualquer alteração — o objeto nunca fica em estado impossível (caneca com -50ml, prancha com 130% de integridade).
- **Retorno booleano:** cada método devolve `true`/`false`, permitindo que quem chama saiba se a ação aconteceu.

## Versionamento

```bash
git add .
git commit -m "feat: adiciona métodos de comportamento e atualiza README"
git push origin main
```
