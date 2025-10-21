package br.com.exemplo.tarefas.service;

import br.com.exemplo.tarefas.dto.NovaTarefaDTO;
import br.com.exemplo.tarefas.model.Tarefa;
import br.com.exemplo.tarefas.repository.InMemoryTarefaRepository;
import br.com.exemplo.tarefas.repository.TarefaRepository;
import br.com.exemplo.tarefas.validation.ValidationException;

public class TarefaService {
    private final TarefaRepository repo;
    public TarefaService(TarefaRepository repo){ this.repo = repo; }
    public Tarefa criar(NovaTarefaDTO dto){
        if(dto==null) throw new ValidationException("Dados obrigatórios ausentes.");
        String titulo = dto.getTitulo()==null? "" : dto.getTitulo().trim();
        if(titulo.isEmpty()) throw new ValidationException("Título é obrigatório.");
        if(titulo.length()>100) throw new ValidationException("Título excede 100 caracteres.");

        long id = (repo instanceof InMemoryTarefaRepository mem) ? mem.proximoId() : System.nanoTime();
        Tarefa tarefa = new Tarefa(id, titulo);
        repo.salvar(tarefa);
        return tarefa;
    }
}
