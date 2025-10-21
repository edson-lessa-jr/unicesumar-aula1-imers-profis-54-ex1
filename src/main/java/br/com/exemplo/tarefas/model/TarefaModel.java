package br.com.exemplo.tarefas.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TarefaModel {
    private final List<Tarefa> tarefas = new ArrayList<>();
    private final List<ModelObserver> observers = new ArrayList<>();
    public void adicionarObservador(ModelObserver o){ observers.add(o); }
    public void removerObservador(ModelObserver o){ observers.remove(o); }
    public List<Tarefa> listar(){ return Collections.unmodifiableList(tarefas); }
    public void adicionar(Tarefa tarefa){
        tarefas.add(tarefa);
        for(ModelObserver o: observers){ o.onTarefaAdicionada(tarefa); }
    }
}
