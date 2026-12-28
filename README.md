# RPG - Jogo de Classes

Jogo simples de RPG em **Java** onde você escolhe uma classe e vê o status + habilidades.

## Classes disponíveis

| Tecla | Classe |
|-------|--------|
| **F** | Mestre do Fogo |
| **C** | Chefe das Coins |
| **V** | Guerreiro do Void |
| **A** | Arqueiro |
| **P** | Paladino |

---

## Como testar online (Replit) — mais fácil

1. Acesse: [https://replit.com](https://replit.com)
2. Clique em **Create Repl**
3. Escolha **Import from GitHub**
4. Cole este link:
   ```
   https://github.com/miguelherdtmikota14-coder/RPG
   ```
5. Clique em **Import**
6. Depois clique em **Run**

Pronto! O jogo roda no navegador.

---

## Como rodar no computador

### Pré-requisito
- Java instalado (JDK 8 ou superior)

### Passos

```bash
# 1. Baixe o projeto
git clone https://github.com/miguelherdtmikota14-coder/RPG.git
cd RPG

# 2. Compile
javac -d out src/rpg/*.java

# 3. Execute
java -cp out rpg.RPG
```

---

## Estrutura do projeto

```
src/
└── rpg/
    ├── RPG.java              ← arquivo principal
    ├── Ser.java              ← classe base
    ├── MestreDoFogo.java
    ├── ChefeDasCoins.java
    ├── GuerreiroDoVoid.java
    ├── Arqueiro.java
    └── Paladino.java
```

---

Feito por **Miguel Herdt**  
Java | Backend | OO
