package br.com.exemplo.tarefas.view;

import br.com.exemplo.tarefas.controller.TarefaController;
import br.com.exemplo.tarefas.model.ModelObserver;
import br.com.exemplo.tarefas.model.Tarefa;
import br.com.exemplo.tarefas.model.TarefaModel;
import br.com.exemplo.tarefas.validation.ValidationException;
import java.util.Scanner;

public class ConsoleView implements ModelObserver {
    private final TarefaController controller;
    private final TarefaModel model;
    public ConsoleView(TarefaController controller, TarefaModel model){
        this.controller = controller; this.model = model;
    }
    public void simularInteracaoUsuario(){
        System.out.println("=== Lista de Tarefas (MVC Console) ===");
        try(Scanner sc = new Scanner(System.in)){
            System.out.print("Digite o título da nova tarefa: ");
            String titulo = sc.nextLine();
            try{
                controller.adicionarTarefa(titulo);
            }catch(ValidationException ex){
                System.out.println("[Erro de validação] " + ex.getMessage());
            }catch(Exception ex){
                System.out.println("[Erro] " + ex.getMessage());
            }
        }
    }
    @Override public void onTarefaAdicionada(Tarefa tarefa){
        System.out.println("Tarefa adicionada: " + tarefa);
        System.out.println("Limpando formulário...\n");
        System.out.println("Tarefas atuais:");
        model.listar().forEach(t -> System.out.println("- " + t.getId() + " | " + t.getTitulo() + " | " + t.getStatus()));
    }
}
