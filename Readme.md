# Projeto BDD: Teste Isolado de Criação de Denúncia

Este projeto demonstra a aplicação da técnica **Behavior-Driven Development (BDD)** para testar a regra de negócio de criação de denúncias do sistema S.O.S. Escola, utilizando Cucumber e JUnit.

A funcionalidade testada é a validação de que **uma denúncia identificada deve obrigatoriamente ter o nome do aluno**.

## Estrutura do Projeto

O teste está isolado do código-fonte principal, utilizando *mocks* para simular o repositório de dados.

- **`complaint.feature`**: Contém a História de Usuário e os Cenários de Teste em Gherkin (inglês).
- **`DenunciaSteps.java`**: Contém as definições dos passos (`@Given`, `@When`, `@Then`) que implementam a lógica de teste.
- **`DenunciaService.java`**: Contém a lógica de negócio isolada.
- **`CucumberTestRunner.java`**: Classe principal para execução dos testes.

## Pré-requisitos

- **Java Development Kit (JDK):** Versão 17 ou superior.
- **Apache Maven:** Versão 3.6.3 ou superior.

## Como Rodar os Testes

1.  Navegue até o diretório raiz do projeto (`DenunciaService_Isolated`).
2.  Execute o comando Maven para limpar, compilar e rodar os testes:

```bash
mvn clean test
```

### Resultado Esperado

O Maven executará os 3 cenários definidos no `complaint.feature`. O resultado esperado é:

- **Tests run: 3**
- **Failures: 0**
- **Errors: 0**
- **Skipped: 0**

Os relatórios detalhados serão gerados em `target/cucumber-reports/cucumber.html`.

![alt text](image.png)