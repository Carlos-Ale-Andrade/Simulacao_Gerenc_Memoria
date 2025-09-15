package Eng_Software_III;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main 
{
    public static void main(String[] args)
    {
            int programa_escolhido = 8;
            Scanner sc = new Scanner(System.in);
            System.out.println("Simulador de Gerenciamento de Memória");
    
            
        

            //instanciando o disco rigido e adicionando programas
            Disco_rigido disco = new Disco_rigido();
            disco.addPrograma("Word");
            disco.addPrograma("Excel");
            disco.addPrograma("PowerPoint");
            disco.addPrograma("Chrome");
        
        //Criando a memoria principal e setando sua capacidade
        Memoria_Principal memoria = new Memoria_Principal();
            memoria.setCapacidade(5000);

        
        while (programa_escolhido > 0)
        {
            System.out.println("Digite o programa que deseja iniciar: ");
                System.out.println("1 - Word");
                System.out.println("2 - Excel");
                System.out.println("3 - PowerPoint");
                System.out.println("4 - Chrome");
                System.out.println("0 - Sair");
                programa_escolhido = sc.nextInt();
            
            if (programa_escolhido == 1)
            {    
                if(memoria.getProcessos().stream().anyMatch(p -> p.getNome().equals("Word")))
                {
                    System.out.println("O programa Word já está na memória principal.");
                }
                else
                {
                    Processo Word = new Processo();
                    Word.setNome("Word");
                    Word.setMapeamento(true);
                    Word.setTamanho(500);
                    disco.removerProcesso("Word");
                
                
                
                    //Verificando se o mapeamento está correto
                    if (Word.getMapeamento() == true)
                    {
                        
                        //Somando a memoria que está sendo usada com o tamanho do programa que está sendo carregado e verificando se tem memoria suficiente
                        if (memoria.getMemoriaUsada() + Word.getTamanho() <= memoria.getCapacidade()) 
                        {
                            memoria.addProcesso(Word);

                            
                            List<String> add = new ArrayList<>();
                            add.add("Word" + " (Tamanho" + Word.getTamanho() + "MB)");
                            ConsoleUI.exibirCaixaDeInformacao("Adicionado na memória", add);
                            memoria.adicionarMemoriaUsada(Word.getTamanho());
                            List<String> infoProcessos = new ArrayList<>();
                            for (Processo p : memoria.getProcessos())
                            {
                                 infoProcessos.add(p.getNome() + " (Tamanho: " + p.getTamanho() + "MB)");
                    
                            }
                            ConsoleUI.exibirCaixaDeInformacao("Processos na memória", infoProcessos);
                        }   
                        else 
                        {
                            Swapping swap = new Swapping();
                            swap.setProgramaEscolhido("Word");
                            swap.setTamanhoProgramaEscolhido(Word.getTamanho());
                            swap.realizarSwapping(memoria, disco);
                            
                        }
                    }
                    else
                    {
                        System.out.println("O programa Word não pode ser carregado na memória principal pois o Mapemaento não está correto.");
                    }
                }
            }

            //Verificando se o programa escolhido é o Excel
            else if (programa_escolhido == 2)
            {
                if(memoria.getProcessos().stream().anyMatch(p -> p.getNome().equals("Excel")))
                {
                    System.out.println("O programa Excel já está na memória principal.");
                }
                else
                {
                    Processo excel = new Processo();
                    excel.setNome("Excel");
                    excel.setMapeamento(true);
                    excel.setTamanho(300);
                    disco.removerProcesso("Excel");
                
                    if (excel.getMapeamento() == true)
                    {
                        

                        //Somando a memoria que está sendo usada com o tamanho do programa que está sendo carregado e verificando se tem memoria suficiente
                        if (memoria.getMemoriaUsada() + excel.getTamanho() <= memoria.getCapacidade()) {
                            memoria.addProcesso(excel);

                            //Adicinando o tamanho do programa que está sendo carregado na memoria usada
                            memoria.adicionarMemoriaUsada(excel.getTamanho());
                            List<String> add = new ArrayList<>();
                            add.add("excel" + " (Tamanho" + excel.getTamanho() + "MB)");
                            ConsoleUI.exibirCaixaDeInformacao("Adicionado na memória", add);
                            List<String> infoProcessos = new ArrayList<>();
                            for (Processo p : memoria.getProcessos())
                            {
                                infoProcessos.add(p.getNome() + " (Tamanho: " + p.getTamanho() + "MB)");
                    
                            }
                            ConsoleUI.exibirCaixaDeInformacao("Processos na memória", infoProcessos);
                        } 
                        else 
                        {
                            Swapping swap = new Swapping();
                            swap.setProgramaEscolhido("Excel");
                            swap.setTamanhoProgramaEscolhido(excel.getTamanho());
                            swap.realizarSwapping(memoria, disco);
                        }
                        
                    }
                    else
                    {
                        System.out.println("O programa Excel não pode ser carregado na memória principal pois o Mapemaento não está correto.");
                    }
                }
            }

            //Verificando se o programa escolhido é o PowerPoint
            else if (programa_escolhido == 3)
            {
                if (memoria.getProcessos().stream().anyMatch(p -> p.getNome().equals("PowerPoint")))
                {
                    System.out.println("O programa PowerPoint já está na memória principal.");
                }
                else
                {
                    
                
                    Processo powerpoint = new Processo();
                    powerpoint.setNome("PowerPoint");
                    powerpoint.setMapeamento(true);
                    powerpoint.setTamanho(400);
                    disco.removerProcesso("PowerPoint");

                    if (powerpoint.getMapeamento() == true)
                    {
                        

                        //Somando a memoria que está sendo usada com o tamanho do programa que está sendo carregado e verificando se tem memoria suficiente
                        if (memoria.getMemoriaUsada() + powerpoint.getTamanho() <= memoria.getCapacidade()) {

                            memoria.addProcesso(powerpoint);
                            //Adicinando o tamanho do programa que está sendo carregado na memoria usada
                            memoria.adicionarMemoriaUsada(powerpoint.getTamanho());
                            List<String> add = new ArrayList<>();
                            add.add("PowerPoint" + " (Tamanho" + powerpoint.getTamanho() + "MB)");
                            ConsoleUI.exibirCaixaDeInformacao("Adicionado na memória", add);
                            List<String> infoProcessos = new ArrayList<>();
                            for (Processo p : memoria.getProcessos())
                            {
                                infoProcessos.add(p.getNome() + " (Tamanho: " + p.getTamanho() + "MB)");
                    
                            }
                            ConsoleUI.exibirCaixaDeInformacao("Processos na memória", infoProcessos);
                        } 
                        else 
                        {
                            Swapping swap = new Swapping();
                            swap.setProgramaEscolhido("PowerPoint");
                            swap.setTamanhoProgramaEscolhido(powerpoint.getTamanho());
                            swap.realizarSwapping(memoria, disco);    
                        }
                    }
                    else
                    {
                        System.out.println("O programa PowerPoint não pode ser carregado na memória principal pois o Mapemaento não está correto.");
                    }
                }
            }

            //Verificando se o programa escolhido é o Chrome
            else if (programa_escolhido == 4)
            {
                if(memoria.getProcessos().stream().anyMatch(p-> p.getNome().equals("Chrome")))
                {
                    System.out.println("O Programa Chrome já está na memória principal.");
                }
                else
                {
                    Processo chrome = new Processo();
                    chrome.setNome("Chrome");
                    chrome.setMapeamento(true);
                    chrome.setTamanho(5000);
                    disco.removerProcesso("Chrome");

                    if (chrome.getMapeamento() == true)
                    {

                        //Somando a memoria que está sendo usada com o tamanho do programa que está sendo carregado e verificando se tem memoria suficiente
                        if (memoria.getMemoriaUsada() + chrome.getTamanho() <= memoria.getCapacidade()) 
                        {
                            memoria.addProcesso(chrome);

                            //Adicinando o tamanho do programa que está sendo carregado na memoria usada
                            memoria.adicionarMemoriaUsada(chrome.getTamanho());
                            
                            
                            
                            List<String> infoProcessos = new ArrayList<>();
                            for (Processo p : memoria.getProcessos())
                            {
                                infoProcessos.add(p.getNome() + " (Tamanho: " + p.getTamanho() + "MB)");
                    
                            }
                            ConsoleUI.exibirCaixaDeInformacao("Processos na memória", infoProcessos);
                        } 
                        else 
                        {
                            Swapping swap = new Swapping();
                            swap.setProgramaEscolhido("Chrome");
                            swap.setTamanhoProgramaEscolhido(chrome.getTamanho());
                            swap.realizarSwapping(memoria, disco);
                        }
                    }
                    else
                    {
                        System.out.println("O programa Chrome não pode ser carregado na memória principal pois o Mapemaento não está correto.");
                    }
                }
            }
            else if (programa_escolhido > 4) 
            {
                System.out.println("Programa invalido");
                
            }
          
            
        }
        sc.close();
    }
        
}
