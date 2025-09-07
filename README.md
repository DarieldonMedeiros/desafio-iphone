# 📱 Desafio iPhone - Digital Innovation One (DIO)

## 📋 Sobre o Projeto

Este projeto é um **desafio prático da Digital Innovation One (DIO)** que implementa um sistema orientado a objetos em Java para simular as funcionalidades básicas de um iPhone. O projeto demonstra conceitos fundamentais de **Programação Orientada a Objetos (POO)**, incluindo **interfaces**, **implementação de múltiplas interfaces** e **polimorfismo**.

## 🎯 Objetivos do Desafio

- Implementar um sistema que simule as funcionalidades de um iPhone
- Demonstrar o uso de interfaces em Java
- Aplicar o conceito de implementação múltipla de interfaces
- Praticar encapsulamento e polimorfismo
- Estruturar um projeto Java seguindo boas práticas de organização

## 🏗️ Arquitetura do Projeto

O projeto está organizado seguindo a estrutura de pacotes Java:

```bash
src/
├── aparelho/
│   └── IPhone.java          # Classe principal que implementa todas as interfaces
├── funcoes/
│   ├── AparelhoTelefonico.java    # Interface para funcionalidades telefônicas
│   ├── NavegadorInternet.java     # Interface para funcionalidades de navegação
│   └── ReprodutorMusical.java     # Interface para funcionalidades musicais
└── IphoneTeste.java         # Classe de teste para demonstrar as funcionalidades
```

### 📊 Diagrama de Classes

[![Diagrama de Classes - Estrutura do Projeto iPhone](https://mermaid.ink/img/pako:eNp1UsFu2zAM_RWDpwxzA9uxY8fYpeguO6wotmGHwhfWYh1htmjQUtAly79PdtLCgztdJFKP7z0SPEHNiqCEusVh-KyxEewqE_ijH_ZsKPj05-Ym-Ea9sHKW5asbdI3tEnLbo1C75x_U0jMbXfMSc48HalCxfDGWxJC9QCbtpUZwunyP56PlGmX1ITiwVrN0j254Lz94F7Vmg1ey1Xcr2jRBN0Vz-HnuYdnE3EOrG691ZTKuI-ELUzADoSWj6B1L2tNplDsWIc0_-bj6r43FnOYu6EU_aXnARpu3tpy0Cz1U-jKBez7g7RMuHaF12OojvpL94wdCaEQrKK04CsE32-EYwuSlArunjioo_VOh_KqgMmNNj-aRuXstE3bNHspnbAcfuV758Vy37C0r08Du2BkLZZylm4kFyhO8QJmku3WaRNu0yLJ8k8ch_PagOFrHWZTusijexskuz84hHCfZaL3dxLu8yLMoSYqiiIsQSOlxq66LPl7nv82N72k?type=png)](https://mermaid.live/edit#pako:eNp1UsFu2zAM_RWDpwxzA9uxY8fYpeguO6wotmGHwhfWYh1htmjQUtAly79PdtLCgztdJFKP7z0SPEHNiqCEusVh-KyxEewqE_ijH_ZsKPj05-Ym-Ea9sHKW5asbdI3tEnLbo1C75x_U0jMbXfMSc48HalCxfDGWxJC9QCbtpUZwunyP56PlGmX1ITiwVrN0j254Lz94F7Vmg1ey1Xcr2jRBN0Vz-HnuYdnE3EOrG691ZTKuI-ELUzADoSWj6B1L2tNplDsWIc0_-bj6r43FnOYu6EU_aXnARpu3tpy0Cz1U-jKBez7g7RMuHaF12OojvpL94wdCaEQrKK04CsE32-EYwuSlArunjioo_VOh_KqgMmNNj-aRuXstE3bNHspnbAcfuV758Vy37C0r08Du2BkLZZylm4kFyhO8QJmku3WaRNu0yLJ8k8ch_PagOFrHWZTusijexskuz84hHCfZaL3dxLu8yLMoSYqiiIsQSOlxq66LPl7nv82N72k)

## 🔧 Funcionalidades Implementadas

### 🎵 Reprodutor Musical

- **Tocar música**: Inicia a reprodução da música atual
- **Pausar música**: Pausa a reprodução atual
- **Selecionar música**: Permite escolher uma música específica para reproduzir

### 📞 Aparelho Telefônico

- **Ligar**: Realiza chamadas para números específicos
- **Atender**: Atende chamadas recebidas
- **Correio de voz**: Inicia o sistema de correio de voz

### 🌐 Navegador de Internet

- **Exibir página**: Abre URLs específicas no navegador
- **Adicionar nova aba**: Cria uma nova aba no navegador
- **Atualizar página**: Recarrega a página atual

## 💻 Como Executar

### Pré-requisitos

- Java Development Kit (JDK) 8 ou superior
- Ambiente de desenvolvimento Java (IDE recomendada)

### Passos para Execução

1. **Clone ou baixe o projeto**

   ```bash
   git clone <url-do-repositorio>
   cd desafio-iphone
   ```

2. **Compile o projeto**

   ```bash
   javac -d out src/*.java src/aparelho/*.java src/funcoes/*.java
   ```

3. **Execute a classe principal**

   ```bash
   java -cp out IphoneTeste
   ```

### Saída Esperada

```bash
Acessando as funções do Reprodutor Musical
Tocando música atual!
Pausando música atual!
Tocando a música Counting Stars - One Republic!

Acessando as funções do Aparelho Telefônico
Fazendo uma ligação para (99) 99999-9999!
Atendendo Ligação!
Iniciando um correio de voz!

Acessando as funções do Navegador de Internet
Exibindo a página https://www.google.com!
Atualizando a página atual!
Abrindo uma nova aba no navegador!
```

## 🎓 Conceitos de POO Demonstrados

### 1. **Interfaces**

- Definição de contratos que especificam quais métodos uma classe deve implementar
- Separação de responsabilidades através das interfaces específicas

### 2. **Implementação Múltipla**

- A classe `IPhone` implementa três interfaces simultaneamente
- Demonstra como um objeto pode ter múltiplos comportamentos

### 3. **Polimorfismo**

- O mesmo objeto pode ser tratado como diferentes tipos (ReprodutorMusical, AparelhoTelefonico, NavegadorInternet)
- Flexibilidade na programação orientada a objetos

### 4. **Encapsulamento**

- Organização do código em pacotes lógicos
- Separação clara entre interfaces e implementações

## 📚 Estrutura das Interfaces

### ReprodutorMusical

```java
public interface ReprodutorMusical {
    void tocar();
    void pausar();
    void selecionarMusica(String musica);
}
```

### AparelhoTelefonico

```java
public interface AparelhoTelefonico {
    void ligar(String numero);
    void atender();
    void iniciarCorreioVoz();
}
```

### NavegadorInternet

```java
public interface NavegadorInternet {
    void exibirPagina(String url);
    void adicionarNovaAba();
    void atualizarPagina();
}
```

## 🚀 Extensibilidade

O projeto foi estruturado para permitir fácil extensão:

- **Novas funcionalidades**: Podem ser adicionadas criando novas interfaces
- **Múltiplas implementações**: Diferentes dispositivos podem implementar as mesmas interfaces
- **Manutenibilidade**: Código organizado e bem estruturado facilita manutenção

## 🎯 Aprendizados do Desafio

Este desafio da DIO proporciona:

1. **Compreensão prática de interfaces** em Java
2. **Implementação de múltiplas interfaces** em uma única classe
3. **Organização de projetos** Java com pacotes
4. **Aplicação de conceitos de POO** em um contexto real
5. **Estruturação de código** seguindo boas práticas

## 📝 Tecnologias Utilizadas

- **Java** - Linguagem de programação principal
- **Interfaces** - Para definição de contratos
- **Pacotes** - Para organização do código
- **Orientação a Objetos** - Paradigma de programação

## 👨‍💻 Autor: Darieldon de Brito Medeiros

Desenvolvido como parte do **Desafio iPhone** da **Digital Innovation One (DIO)**.

---

_Este projeto é parte do curso de Programação Orientada a Objetos da DIO e demonstra conceitos fundamentais de Java e POO com uma implementação prática e didática._
