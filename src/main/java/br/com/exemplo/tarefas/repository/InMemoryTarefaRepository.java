package br.com.exemplo.tarefas.repository;

import br.com.exemplo.tarefas.model.Tarefa;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

public class InMemoryTarefaRepository implements TarefaRepository {
    private final List<Tarefa> banco = new ArrayList<>();
    private final AtomicLong sequencia = new AtomicLong(1L);
    public long proximoId(){ return sequencia.getAndIncrement(); }
    @Override public Tarefa salvar(Tarefa tarefa){ banco.add(tarefa); return tarefa; }
    @Override public List<Tarefa> listar(){ return new ArrayList<>(banco); }
}
