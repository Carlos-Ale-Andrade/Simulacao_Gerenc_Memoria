package Eng_Software_III;

import java.util.Collections;
import java.util.List;

public class ConsoleUI {

   
    public static void exibirCaixaDeInformacao(String titulo, List<String> linhas) {
      
        int larguraMaxima = titulo.length();
        for (String linha : linhas) {
            if (linha.length() > larguraMaxima) {
                larguraMaxima = linha.length();
            }
        }

        int larguraInterna = larguraMaxima + 2; 

        
        char cantoSE = '╔'; 
        char cantoSD = '╗'; 
        char cantoIE = '╚'; 
        char cantoID = '╝'; 
        char barraH = '═';  
        char barraV = '║';  
        char divE = '╠';   
        char divD = '╣';   

       
        System.out.print(cantoSE);
        System.out.print(String.join("", Collections.nCopies(larguraInterna, String.valueOf(barraH))));
        System.out.println(cantoSD);

        
        System.out.printf("%c %-" + larguraMaxima + "s %c%n", barraV, titulo, barraV);

       
        if (!linhas.isEmpty()) {
            System.out.print(divE);
            System.out.print(String.join("", Collections.nCopies(larguraInterna, String.valueOf(barraH))));
            System.out.println(divD);
        }

        
        for (String linha : linhas) {
            System.out.printf("%c %-" + larguraMaxima + "s %c%n", barraV, linha, barraV);
        }

        // 5. Linha Inferior
        System.out.print(cantoIE);
        System.out.print(String.join("", Collections.nCopies(larguraInterna, String.valueOf(barraH))));
        System.out.println(cantoID);
    }
}