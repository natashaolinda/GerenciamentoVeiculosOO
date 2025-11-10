# Sistema de Gerenciamento de Veículos 

Este projeto implementa um sistema simples de gerenciamento de veículos, utilizando conceitos fundamentais da Programação Orientada a Objetos (POO) em Java, conforme solicitado na atividade.

## Conceitos de POO Aplicados

| Conceito | Classes de Implementação | Detalhes |
| :--- | :--- | :--- |
| **Classe Abstrata** | `Veiculo.java` | Define a estrutura básica e o método abstrato `informacoesVeiculo()`. |
| **Herança** | `Carro.java` e `Moto.java` | Ambas as classes herdam de `Veiculo`, reutilizando e estendendo seus atributos e métodos. |
| **Encapsulamento** | `Veiculo.java` e `Moto.java` | Os atributos `ano` (em `Veiculo`) e `cilindrada` (em `Moto`) são `private` e acessados exclusivamente por métodos *Getters* e *Setters*. |
| **Polimorfismo** | `Carro.java` e `Moto.java` | O método `informacoesVeiculo()` é implementado de forma específica em cada subclasse. |

##  Estrutura do Projeto

* `src/`: Contém todos os arquivos fonte Java.
    * `Veiculo.java`: Classe abstrata.
    * `Carro.java`: Classe concreta, adiciona o atributo `numeroPortas` (público).
    * `Moto.java`: Classe concreta, adiciona o atributo `cilindrada` (privado).
    * `Main.java`: Classe de execução, instancia e testa os objetos.
* `README.md`: Este arquivo.

##  Como Executar o Programa

O projeto foi desenvolvido e testado utilizando o IntelliJ IDEA e o JDK 25.

1.  **Abrir:** Clone este repositório e abra a pasta `GerenciamentoVeiculosOO` no IntelliJ.
2.  **Compilar e Executar:** Abra o arquivo **`Main.java`**.
3.  Clique com o botão direito no código e selecione **"Run 'Main.main()'"** para compilar e visualizar a saída no console.

A saída irá exibir os detalhes completos do objeto `Carro` e `Moto`, demonstrando o uso dos atributos públicos e o acesso aos atributos privados via *Getters*.