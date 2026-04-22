# GCT052 - POO: Encapsulamento e Integridade em Java

Projeto focado na transição de um modelo de dados exposto para uma arquitetura protegida por encapsulamento e cópias defensivas.

## Como Executar
1. **Compilar:** `javac encapsulamento/model/*.java encapsulamento/app/*.java`
2. **Teste A (Vulnerável):** `java encapsulamento.app.App`
3. **Teste B/C (Protegido):** `java encapsulamento.app.AppRefatorado`

---

## Evolução do Código

### Parte A: O Problema (App.java)
O código original permitia estados inválidos devido ao uso de atributos `public`:
* **Corrupção de Dados:** Saldo e limites alterados para valores negativos (ex: -1.000.000).
* **Nulidade:** Titulares e nomes definidos como `null`, quebrando a lógica do sistema.

### Parte B: Encapsulamento (ContaRefatorado.java)
Aplicação de modificadores `private` e métodos de controle:
* **Validação:** O método `setLimite` impede valores negativos via `IllegalArgumentException`.
* **Regras de Negócio:** Métodos `sacar` e `transferir` agora validam saldo e limites antes da operação.

### Parte C: Cópia Defensiva (ClienteRefatorado.java)
Proteção contra o vazamento de referências mutáveis:
* **Getters Seguros:** O método `getEnderecoImutavel` retorna uma **nova instância** do objeto.
* **Resultado:** Alterações feitas no objeto retornado não afetam o atributo interno da classe `ClienteRefatorado`.

---
*Saída do console em `AppRefatorado.java` confirma a eficácia das travas de segurança.*
