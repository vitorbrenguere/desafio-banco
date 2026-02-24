# 🏦 Banco VB - Sistema Bancário em Java

O **Banco VB** é uma aplicação de console desenvolvida para demonstrar o domínio dos pilares da **Programação Orientada a Objetos (POO)** e a manipulação de fluxos complexos em Java. O sistema simula um terminal bancário onde é possível gerenciar contas Corrente e Poupança, realizar operações financeiras e visualizar extratos detalhados.

## 🚀 Funcionalidades

* **Seleção de Contas:** Alternância dinâmica entre Conta Corrente e Conta Poupança.
* **Operações Financeiras:** Depósitos e saques com validação de saldo.
* **Extrato Local:** Histórico específico de transações da conta selecionada.
* **Extrato Global:** Relatório consolidado no menu principal mostrando todas as movimentações do cliente e o saldo total (patrimônio).
* **Navegação Inteligente:** Menus aninhados que permitem múltiplas operações sem encerrar a aplicação.

## 🛠️ Conceitos de Programação Aplicados

Este projeto foi construído focando em boas práticas e conceitos fundamentais:

* **Herança:** Utilização de uma classe base `Conta` para as especializações `Corrente` e `Poupanca`.
* **Polimorfismo:** Manipulação de objetos através de uma referência comum (`contaAtiva`), permitindo que o sistema execute métodos específicos de cada tipo de conta em tempo de execução.
* **Encapsulamento:** Proteção dos dados sensíveis (saldos) e uso de métodos de acesso.
* **Collections (ArrayList):** Gerenciamento de histórico de transações em memória.
* **Lógica de Fluxo:** Implementação de loops aninhados (`while`) e controle de estado do sistema.

## 📋 Como Executar

> **Requisito:** Certifique-se de ter o JDK (Java Development Kit) instalado (versão 17 ou superior recomendada).

1. **Clone o repositório:**
   ```bash
   git clone [https://github.com/seu-usuario/desafio-banco.git](https://github.com/seu-usuario/desafio-banco.git)
   
2. **Compile o projeto:**
   ```bash
   javac Main.java

3. **Execute a aplicação:**
   ```bash
   java Main


Desenvolvido por Vítor Brenguere      
