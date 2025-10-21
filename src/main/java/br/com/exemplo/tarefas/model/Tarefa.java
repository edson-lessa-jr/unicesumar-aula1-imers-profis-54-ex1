package br.com.exemplo.tarefas.model;

import java.util.Objects;

public class Tarefa {
    private final long id;
    private String titulo;
    private Status status;
    public enum Status { ABERTA, CONCLUIDA }
    public Tarefa(long id, String titulo) {
        this.id = id; this.titulo = titulo; this.status = Status.ABERTA;
    }
    public long getId() { return id; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public Status getStatus() { return status; }
    public void concluir() { this.status = Status.CONCLUIDA; }
    @Override public boolean equals(Object o){ return o instanceof Tarefa t && t.id==id; }
    @Override public int hashCode(){ return Objects.hash(id); }
    @Override public String toString(){ return "Tarefa{id="+id+", titulo='"+titulo+"', status="+status+"}"; }
}
