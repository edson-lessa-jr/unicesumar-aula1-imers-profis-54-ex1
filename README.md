# Projeto MVC Tarefas (Console)

**Autor:** prof Edson Orivaldo Lessa Junior
**Disciplina:** Imersão Profissional
**Ciclo:** 54
**Universidade:** Unicesumar

-----

## 1\. Objetivo do Projeto

Este é um projeto de console simples para gerenciamento de tarefas (TODO list). O principal objetivo é demonstrar, de forma didática, a aplicação do padrão de arquitetura **MVC (Model-View-Controller)** em Java.

Além do MVC, o projeto exemplifica outros conceitos importantes de desenvolvimento de software:

* **Camada de Serviço (Service Layer):** Separa as regras de negócio da lógica de controle.
* **Camada de Repositório (Repository Pattern):** Abstrai o acesso aos dados (no caso, uma lista em memória).
* **DTO (Data Transfer Object):** Utiliza objetos simples para transferir dados entre as camadas.
* **Padrão Observer:** Permite que a View "observe" o Model e se atualize automaticamente quando os dados mudam.
* **Injeção de Dependência (manual):** Na classe `Main`, vemos como as classes são "conectadas" umas às outras.

## 2\. Como Executar

O projeto utiliza o Maven para gerenciar dependências e execução. Para compilar e rodar a aplicação via console, utilize o comando:

```bash
mvn -q exec:java
```

Ao executar, o programa solicitará que você "Digite o título da nova tarefa:". Após digitar e pressionar Enter, a aplicação processará a entrada e exibirá a lista de tarefas atual.

## 3\. Arquitetura e Camadas

O código está organizado nos seguintes pacotes, que representam as camadas da aplicação:

### `model` (Model)

Representa os dados e o estado da aplicação.

* `Tarefa.java`: A entidade de domínio. É um "POJO" (Plain Old Java Object) que representa *o que é* uma tarefa (id, titulo, status).
* `TarefaModel.java`: O "Model" do MVC. Ele gerencia o estado da aplicação, ou seja, a lista de tarefas (`List<Tarefa>`). É ele quem a View irá observar.
* `ModelObserver.java`: Uma interface simples para implementar o Padrão Observer.

### `view` (View)

A camada de apresentação, responsável pela interação com o usuário.

* `ConsoleView.java`: Implementa a interface `ModelObserver`. É responsável por:
    1.  Exibir informações no console.
    2.  Capturar a entrada do usuário (usando `Scanner`).
    3.  Chamar o Controller quando o usuário realiza uma ação.
    4.  Atualizar a si mesma (imprimindo a nova lista) quando o Model a notifica (`onTarefaAdicionada`).

### `controller` (Controller)

O "maestro" da aplicação. Ele faz a ponte entre a View e o Model/Service.

* `TarefaController.java`: Recebe as requisições da View (ex: `adicionarTarefa`), processa essas requisições (chamando o `TarefaService`) e, por fim, atualiza o `TarefaModel`.

### `service` (Camada de Serviço)

Contém a lógica de negócio (regras) da aplicação.

* `TarefaService.java`: Responsável por validar os dados recebidos do Controller (ex: o título não pode ser vazio ou muito longo) e orquestrar a criação da entidade `Tarefa`, utilizando o Repositório para persisti-la.

### `repository` (Camada de Repositório)

Camada responsável pelo acesso e persistência dos dados.

* `TarefaRepository.java`: É a **interface** (o contrato) que define *quais* operações de dados são permitidas (ex: `salvar`, `listar`).
* `InMemoryTarefaRepository.java`: É a **implementação** do contrato. Neste exemplo, os dados são salvos em uma `ArrayList` em memória, simulando um banco de dados. Também controla a geração de IDs.

### `dto` (Data Transfer Object)

Objetos simples usados para transportar dados entre as camadas, evitando expor as entidades de domínio.

* `NovaTarefaDTO.java`: Um objeto simples que carrega apenas o `titulo` da nova tarefa. É usado para passar a informação da `Controller` para a `Service`.

## 4\. Fluxo de Execução: Adicionando uma Tarefa

Para entender como as peças se conectam, este é o fluxo passo a passo quando você adiciona uma nova tarefa:

1.  **`Main.java` (Inicialização):**

    * Cria todas as instâncias necessárias: `Repository`, `Service`, `Model`, `Controller` e `View`.
    * "Injeta" as dependências (ex: passa o `Service` e o `Model` para o construtor do `Controller`).
    * Registra a `View` como uma observadora do `Model` (`model.adicionarObservador(view)`).
    * Inicia a simulação na `View` (`view.simularInteracaoUsuario()`).

2.  **`ConsoleView` (Captura):**

    * Espera o usuário digitar o título da tarefa (`Scanner`).
    * Quando o usuário pressiona Enter, a `View` **não** mexe nos dados. Ela chama o Controller: `controller.adicionarTarefa(tituloDigitado)`.

3.  **`TarefaController` (Delegação):**

    * Recebe o `titulo`.
    * Cria um `NovaTarefaDTO` com esse título.
    * Chama o serviço para processar a lógica de negócio: `service.criar(dto)`.

4.  **`TarefaService` (Lógica de Negócio):**

    * Recebe o `NovaTarefaDTO`.
    * Valida os dados (ex: `titulo.isEmpty()`). Se for inválido, lança uma `ValidationException`.
    * Pede um novo ID ao `InMemoryTarefaRepository`.
    * Cria a entidade `Tarefa` com o ID e o título.
    * Salva a nova tarefa no repositório: `repo.salvar(tarefa)`.
    * Retorna a `Tarefa` que acabou de ser criada para o Controller.

5.  **`TarefaController` (Atualização do Estado):**

    * Recebe a `Tarefa` criada pelo serviço.
    * Informa o `TarefaModel` sobre a nova tarefa: `model.adicionar(criada)`.

6.  **`TarefaModel` (Notificação):**

    * Adiciona a nova tarefa à sua lista interna (`tarefas.add(tarefa)`).
    * **Notifica** todos os seus observadores (neste caso, a `ConsoleView`) de que uma tarefa foi adicionada, chamando `o.onTarefaAdicionada(tarefa)`.

7.  **`ConsoleView` (Reação):**

    * O método `onTarefaAdicionada(Tarefa tarefa)` é disparado.
    * A `View` imprime a mensagem "Tarefa adicionada: ..."
    * A `View` então solicita ao `Model` a lista completa de tarefas (`model.listar()`) e a exibe no console.