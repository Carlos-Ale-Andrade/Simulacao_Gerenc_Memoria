package Eng_Software_III;
import java.util.ArrayList;
import java.util.List;
//Função da classe Swapping: Pegar o programa escolhido e seu tamanho, verificar os programas que estão na memoria e seu tamanho
// retirar um ou mais programas da memoria principal para o disco rigido, liberando memoria suficiente para carregar o programa escolhido
// e depois carregar o programa escolhido na memoria principal
public class Swapping {
    public String programaEscolhido;
    public int tamanhoProgramaEscolhido;
    public void setProgramaEscolhido(String programaEscolhido) 
    {
        this.programaEscolhido = programaEscolhido;
    }
    public String getProgramaEscolhido()
    {
        return programaEscolhido;
    }
    public void setTamanhoProgramaEscolhido(int tamanhoProgramaEscolhido) 
    {
        this.tamanhoProgramaEscolhido = tamanhoProgramaEscolhido;
    }
    public int getTamanhoProgramaEscolhido()
    {
        return tamanhoProgramaEscolhido;
    }
    public void realizarSwapping(Memoria_Principal memoria, Disco_rigido disco)
    {
        List<Processo> processosNaMemoria = memoria.getProcessos();
        List<Processo> copia = new ArrayList<>(processosNaMemoria);
        List<String> processoRemovido = new ArrayList<>();
        for (Processo p : memoria.getProcessos())
                {
                    processoRemovido.add(p.getNome() + " (Tamanho: " + p.getTamanho() + "MB)");
                    
                }
                ConsoleUI.exibirCaixaDeInformacao("Removidos da memória", processoRemovido);
                
        
        for (Processo c : copia)
        {
            memoria.removeProcesso(c);
            disco.addPrograma(c.getNome());
            
    
            if (tamanhoProgramaEscolhido <= memoria.getCapacidade() - memoria.getMemoriaUsada())
            {
                
                
                
                Processo programa1 = new Processo();
                programa1.setTamanho(tamanhoProgramaEscolhido);
                programa1.setNome(programaEscolhido);


                List<String> add = new ArrayList<>();
                add.add(programa1.getNome() + " (Tamanho: " + programa1.getTamanho() + "MB)");
                ConsoleUI.exibirCaixaDeInformacao("Adicionado na memória", add);

                
                memoria.addProcesso(programa1);
                memoria.adicionarMemoriaUsada(tamanhoProgramaEscolhido);
                List<String> infoProcessos = new ArrayList<>();
                for (Processo p : memoria.getProcessos())
                {
                    infoProcessos.add(p.getNome() + " (Tamanho: " + p.getTamanho() + "MB)");
                    
                }
                ConsoleUI.exibirCaixaDeInformacao("Processos na memória", infoProcessos);
                break;
            }
        }    
    }
}
