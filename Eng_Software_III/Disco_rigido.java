package Eng_Software_III;

import java.util.ArrayList;
import java.util.List;

public class Disco_rigido {
    public int capacidade;
    //Lista de programas que serão chamados pelo Processo.java
    public List<String> programas = new ArrayList<>();

    public void addPrograma(String programa) 
    {
        programas.add(programa);
    }
    public void removerProcesso(String programa)
    {
        programas.remove(programa);
    }

    public List<String> getProgramas()
    {
        return programas;
    }

    public void setCapacidade(int capacidade) 
    {
        this.capacidade = capacidade;
    }

    public int getCapacidade() 
    {
        return capacidade;
    }
}
