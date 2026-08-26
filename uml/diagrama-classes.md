# Diagrama de Classes (UML)

Os métodos novos desta entrega estão marcados com `<< novo >>` na lista abaixo do diagrama.

## Mermaid (renderiza direto no GitHub)

```mermaid
classDiagram
    class Caneca {
        -String modelo
        -String cor
        -int capacidadeMl
        -int conteudoMl
        -boolean limpa
        +Caneca(String modelo, String cor, int capacidadeMl)
        +encher(int ml) boolean
        +beber(int ml) boolean
        +lavar() boolean
        +exibirStatus() void
        +getConteudoMl() int
        +isLimpa() boolean
    }

    class PranchaDeSurf {
        -String modelo
        -double tamanhoPes
        -int quilhas
        -boolean parafinada
        -boolean naAgua
        -int integridade
        +PranchaDeSurf(String modelo, double tamanhoPes, int quilhas)
        +passarParafina() boolean
        +entrarNaAgua() boolean
        +pegarOnda(double alturaMetros) boolean
        +sairDaAgua() boolean
        +reparar(int pontos) boolean
        +exibirStatus() void
        +getIntegridade() int
    }

    class Main {
        +main(String[] args) void
    }

    Main ..> Caneca : instancia e usa
    Main ..> PranchaDeSurf : instancia e usa
```

## Métodos adicionados nesta entrega

| Classe | Método novo | Atributo(s) que ele altera |
|---|---|---|
| Caneca | `encher(int ml)` | `conteudoMl` |
| Caneca | `beber(int ml)` | `conteudoMl`, `limpa` |
| Caneca | `lavar()` | `limpa` |
| PranchaDeSurf | `passarParafina()` | `parafinada` |
| PranchaDeSurf | `entrarNaAgua()` | `naAgua` |
| PranchaDeSurf | `pegarOnda(double)` | `integridade` |
| PranchaDeSurf | `sairDaAgua()` | `naAgua`, `parafinada` |
| PranchaDeSurf | `reparar(int)` | `integridade` |

## PlantUML (caso o professor peça .puml)

```plantuml
@startuml
class Caneca {
  - modelo : String
  - cor : String
  - capacidadeMl : int
  - conteudoMl : int
  - limpa : boolean
  + encher(ml : int) : boolean
  + beber(ml : int) : boolean
  + lavar() : boolean
  + exibirStatus() : void
}

class PranchaDeSurf {
  - modelo : String
  - tamanhoPes : double
  - quilhas : int
  - parafinada : boolean
  - naAgua : boolean
  - integridade : int
  + passarParafina() : boolean
  + entrarNaAgua() : boolean
  + pegarOnda(alturaMetros : double) : boolean
  + sairDaAgua() : boolean
  + reparar(pontos : int) : boolean
  + exibirStatus() : void
}

class Main {
  + main(args : String[]) : void
}

Main ..> Caneca
Main ..> PranchaDeSurf
@enduml
```
