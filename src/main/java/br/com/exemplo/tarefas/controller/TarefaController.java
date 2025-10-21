package br.com.exemplo.tarefas.controller;

import br.com.exemplo.tarefas.dto.NovaTarefaDTO;
import br.com.exemplo.tarefas.model.Tarefa;
import br.com.exemplo.tarefas.model.TarefaModel;
import br.com.exemplo.tarefas.service.TarefaService;

public class TarefaController {
    private final TarefaService service;
    private final TarefaModel model;
    public TarefaController(TarefaService service, TarefaModel model){
        this.service = service; this.model = model;
    }
    public void adicionarTarefa(String titulo){
        NovaTarefaDTO dto = new NovaTarefaDTO(titulo);
        Tarefa criada = service.criar(dto);
        model.adicionar(criada);
    }
}
