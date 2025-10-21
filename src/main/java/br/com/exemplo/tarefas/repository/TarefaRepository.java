package br.com.exemplo.tarefas.repository;

import br.com.exemplo.tarefas.model.Tarefa;
import java.util.List;

public interface TarefaRepository {
    Tarefa salvar(Tarefa tarefa);
    List<Tarefa> listar();
}
