package Eng_Software_III;
import java.util.ArrayList;
import java.util.List;

public class Memoria_Principal {
    public int capacidade;
    public int memoriaUsada = 0;
    public List<Processo> processos = new ArrayList<>();

    public void setCapacidade(int capacidade) 
    {
        this.capacidade = capacidade;
    }

    public int getCapacidade() 
    {
        return capacidade;
    }
    public List<Processo> getProcessos() {
        return processos;
    }

    public void addProcesso(Processo processo) {
        processos.add(processo);
    }
    public void removeProcesso(Processo processo) {
        processos.remove(processo);
        removerMemoriaUsada(processo.getTamanho());
    }
    public int getMemoriaUsada() {
        return memoriaUsada;
    }
    public void adicionarMemoriaUsada(int tamanho) {
        this.memoriaUsada += tamanho;
    }
    public void removerMemoriaUsada(int tamanho)
    {   
        this.memoriaUsada -= tamanho;
    }
}