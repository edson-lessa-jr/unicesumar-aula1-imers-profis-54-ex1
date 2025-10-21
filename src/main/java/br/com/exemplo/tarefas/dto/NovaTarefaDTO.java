package br.com.exemplo.tarefas.dto;

public class NovaTarefaDTO {
    private String titulo;
    public NovaTarefaDTO() {}
    public NovaTarefaDTO(String titulo) { this.titulo = titulo; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
}
