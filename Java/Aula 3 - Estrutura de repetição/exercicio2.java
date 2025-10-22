//Exercicio 2, lista 2, condicionais e repetição
/* 2) Escrever um algoritmo para ler nome e a sigla do estado civil de uma pessoa e verificar a classificação:

Sigla			Classificação
S				Solteiro 
C				Casado 	
V				Viúvo 
D				Divorciado */
import java.util.Scanner;
public class exercicio2 {
    public static void main(String[] args){
        @SuppressWarnings("resource")
        Scanner entrada = new Scanner(System.in);
        String nome,sigla;

        System.out.println("Digite seu nome: ");
        nome = entrada.nextLine();
        System.out.println("Digite seu estado civil: ");
        sigla = entrada.nextLine();

        if (sigla.equals("")) {
            System.out.println("Entrada vazia!");
        }
        else if (sigla.equalsIgnoreCase("S")) {
            System.out.println(nome + ", seu estado civil é solteiro");
        }
        else if (sigla.equalsIgnoreCase("C")) {
            System.out.println(nome + ", seu estado civil é casado");
        }
        else if (sigla.equalsIgnoreCase("V")) {
            System.out.println(nome + ", seu estado civil é viúvo");
        }
        else if (sigla.equalsIgnoreCase("D")) {
            System.out.println(nome + ", seu estado civil é divorciado");
        }
        else {
            System.out.println("Desculpe, não entendi");
        }
    }
}
