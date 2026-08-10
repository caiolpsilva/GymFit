# Sistema de Gestão de Academia | ![Java](https://img.shields.io/badge/Java-17+-red?logo=java)

O **Sistema de Gestão de Academia** é uma aplicação de console em Java que implementa um sistema para gerenciar alunos, treinos e fichas de treino. A aplicação permite cadastrar alunos com diferentes planos, criar exercícios com cálculo automático de volume, montar fichas de treino personalizadas com aplicação de descontos fidelidade, calcular IMC com classificação automática e gerar relatórios completos de cada ficha com resumo de exercícios, volumes e valores de mensalidade.

## Funcionalidades

- **Cadastro de alunos** com validação de plano e dados físicos
- **Atributos de aluno**:
    - Nome, idade, peso e altura
    - Plano (básico / intermediário / premium)
    - Meses ativos (para elegibilidade a desconto fidelidade)
- **Criação de treinos** com cálculo automático de volume
- **Atributos de treino**:
    - Nome do exercício, séries, repetições e carga (kg)
    - Volume total derivado (séries × repetições × carga)
    - Aviso automático para cargas acima de 100kg
- **Montagem de fichas de treino**:
    - Associação com aluno e array de treinos (composição)
    - Cálculo de volume total da ficha (acumulação com for-each)
    - Aplicação condicional de desconto fidelidade (15%)
    - Impressão numerada de exercícios (for tradicional com índice)
- **Utilitários estáticos**:
    - Cálculo e classificação de IMC (Abaixo / Normal / Sobrepeso / Obesidade)
    - Formatação de volume com separador de milhar brasileiro
- **Tratamento de dados**:
    - Normalização de plano no construtor (`toLowerCase()`)
    - Validação de valores negativos no cálculo de volume
    - Switch com default seguro para planos inválidos

## Conceitos de Java utilizados

- Programação Orientada a Objetos (POO): classes de domínio bem definidas (`Aluno`, `Treino`, `FichaDeTreino`).
- Composição: `FichaDeTreino` contém `Aluno` e `Treino[]` como atributos.
- Arrays tradicionais: declaração, inicialização, iteração com `for` e `for-each`.
- Acumuladores: soma de volumes com variável externa ao loop.
- Métodos estáticos: classe utilitária `CalculadoraAcademia` sem construtor.
- Modificadores de acesso: métodos `public` (API externa), `private` (detalhes internos).
- Atributos derivados: `volumeTotal`, `mensalidadeFinal`, `volumeTotalFicha` calculados no construtor.
- Lógica condicional composta: `&&`, `!equals()`, `if/else if/else` encadeado.
- Switch com default: fallback seguro para planos inválidos.
- Formatação de saída: `String.format()` com locale brasileiro.
- Data e hora: `LocalDate` para registro de data da ficha.

## Estrutura de Arquivos

    academia-gestao/
    ├── src/
    │   └── br/
    │       └── com/
    │           └── academia/
    │               ├── model/
    │               │   ├── Aluno.java
    │               │   ├── Treino.java
    │               │   └── FichaDeTreino.java
    │               ├── util/
    │               │   └── CalculadoraAcademia.java
    │               └── AppAcademia.java
    └── README.md

## Operações (Mapeadas para Fluxo da Academia)

### Create (Criar)
- **Cadastrar aluno**: instância de `Aluno` com nome, idade, plano, meses ativos, peso e altura. O construtor normaliza o plano para minúsculas.
- **Criar treino**: instância de `Treino` com exercício, séries, repetições e carga. O construtor calcula o volume automaticamente e exibe aviso se a carga exceder 100kg.
- **Montar ficha de treino**: instância de `FichaDeTreino` recebendo `Aluno`, `Treino[]` e mensalidade original. O construtor calcula volume total e mensalidade final (com desconto se elegível).

### Read (Ler)
- **Resumo da ficha**: método `imprimirResumo()` exibe dados do aluno, lista numerada de exercícios com volumes individuais, volume total da ficha, IMC classificado e mensalidade (original e com desconto se aplicável).
- **Consulta de elegibilidade**: método `temDescontoFidelidade()` retorna boolean indicando se o aluno atende aos critérios (>6 meses ativos e plano não básico).
- **Limite de aulas**: método `getLimiteAulasSemana()` retorna o limite conforme o plano do aluno.

### Calculate (Calcular)
- **Volume do treino**: método privado `calcularVolume()` em `Treino` (séries × repetições × carga) com validação de valores negativos.
- **Volume da ficha**: método privado `calcularVolumeTotal()` em `FichaDeTreino` usando for-each com acumulador.
- **Mensalidade final**: método privado `calcularMensalidadeFinal()` aplica 15% de desconto condicional baseado em `aluno.temDescontoFidelidade()`.
- **IMC**: método estático `classificarIMC(peso, altura)` em `CalculadoraAcademia` com classificação em 4 faixas via if/else if encadeado.
- **Formatação de volume**: método estático `formatarVolume(double)` em `CalculadoraAcademia` com separador de milhar brasileiro.

### Validate (Validar)
- **Plano inválido**: switch com default em `getLimiteAulasSemana()` retorna limite básico e exibe aviso.
- **Valores negativos**: `calcularVolume()` retorna 0 e exibe mensagem de erro.
- **Dados de IMC inválidos**: `classificarIMC()` retorna "Dados inválidos" se peso ou altura forem ≤ 0.

## Como executar

**Pré-requisito**: JDK 17 ou superior instalado.

1. Abra o PowerShell na pasta raiz do projeto (onde está a pasta `src`).
2. Compile o projeto criando um diretório `out`:

   mkdir out; javac -d out (Get-ChildItem -Path .\src -Recurse -Filter *.java | ForEach-Object { $_.FullName })

3. Execute a aplicação:

   java -cp out br.com.academia.AppAcademia

### Alternativa usando IDE

1. Abra o projeto em uma IDE como IntelliJ IDEA ou Eclipse.
2. Execute a classe `br.com.academia.AppAcademia` diretamente pela IDE.