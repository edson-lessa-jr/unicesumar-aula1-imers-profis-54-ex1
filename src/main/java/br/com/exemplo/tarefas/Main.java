package br.com.exemplo.tarefas;

import br.com.exemplo.tarefas.controller.TarefaController;
import br.com.exemplo.tarefas.model.TarefaModel;
import br.com.exemplo.tarefas.repository.InMemoryTarefaRepository;
import br.com.exemplo.tarefas.service.TarefaService;
import br.com.exemplo.tarefas.view.ConsoleView;

public class Main {
    public static void main(String[] args) {
        TarefaModel model = new TarefaModel();
        InMemoryTarefaRepository repo = new InMemoryTarefaRepository();
        TarefaService service = new TarefaService(repo);
        TarefaController controller = new TarefaController(service, model);
        ConsoleView view = new ConsoleView(controller, model);
        model.adicionarObservador(view);
        view.simularInteracaoUsuario();
    }
}
