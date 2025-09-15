package Eng_Software_III;

public class Processo {
    public String nome;
    public boolean mapeamento;
    public int tamanho;
    public void setNome(String nomedoProcesso) {
        this.nome = nomedoProcesso;
    }
    public String getNome()
    {
        return nome;
    }
    public void setMapeamento(boolean mapeamento) 
    {
        this.mapeamento = mapeamento;
    }
    public boolean getMapeamento()
    {
        return mapeamento;
    }
    public void setTamanho(int tamanho) 
    {
        this.tamanho = tamanho;
    }
    public int getTamanho()
    {
        return tamanho;
    }
    public String nomeProcessoString()
    {
        return nome;

    }
}
