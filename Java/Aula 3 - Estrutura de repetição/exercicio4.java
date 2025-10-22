//Exercicio 4, lista 2, condicionais e repetição
/* 4) Escrever um algoritmo para ler dois valores e escolher a operação matemática desejada (adição, subtração, multiplicação e divisão). Ao final exibir o resultado.

Exemplo:  valor1 =  2
			 valor2 =  3
               operação = adição
               Resultado = 5 */

import java.util.Scanner;
public class exercicio4 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        double valor1,valor2,resultado;
        String operacao;

        System.out.println("Digite a operação: ");
        operacao = entrada.nextLine();
        System.out.println("Digite o primeiro valor: ");
        valor1 = entrada.nextDouble();
        System.out.println("Digite o segundo valor: ");
        valor2 = entrada.nextDouble();
        

        if (operacao.equalsIgnoreCase("a") || operacao.equalsIgnoreCase("adição") || operacao.equalsIgnoreCase("adicao")) {
            resultado = valor1 + valor2;
            System.out.println("O resultado é "+ resultado); 
        }
        else if (operacao.equalsIgnoreCase("s") || operacao.equalsIgnoreCase("subtração") || operacao.equalsIgnoreCase("subtracao")) {
            resultado = valor1 - valor2;
            System.out.println("O resultado é "+ resultado); 
        }
        else if (operacao.equalsIgnoreCase("m") || operacao.equalsIgnoreCase("multiplicação") || operacao.equalsIgnoreCase("multiplicacao")) {
            resultado = valor1 * valor2;
            System.out.println("O resultado é "+ resultado); 
        }
        else if (operacao.equalsIgnoreCase("d") || operacao.equalsIgnoreCase("divisão") || operacao.equalsIgnoreCase("divisao")) {
            resultado = valor1 / valor2;
            System.out.println("O resultado é "+ resultado); 
        }
    }
}
