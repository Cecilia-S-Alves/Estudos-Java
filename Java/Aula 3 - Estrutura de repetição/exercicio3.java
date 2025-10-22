//Exercicio 3, lista 2, condicionais e repetição
/* 3) Construir um algoritmo para cadastrar os dados de um funcionário, a partir dos dados de entrada: nome, cargo e salário. 

Sigla		Cargo		
T			Técnico		
E			Engenheiro de Software
A			Analista Sistemas
P			Programador
W			Web-Designer
G			Gerente Projetos */

import java.util.Scanner;

public class exercicio3 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        String nome,sigla;
        double salario;

        System.out.println("Digite seu nome: ");
        nome = entrada.nextLine();
        System.out.println("Digite seu cargo: ");
        sigla = entrada.nextLine();
        System.out.println("Digite seu salario: ");
        salario = entrada.nextDouble();

        if (sigla.equals("")) {
            System.out.println("Entrada vazia!");
        }
        else if (sigla.equalsIgnoreCase("T")) {
            System.out.println(nome + " recebe " + salario + " reais e seu cargo é Técnico");
        }
        else if (sigla.equalsIgnoreCase("E")) {
            System.out.println(nome + " recebe " + salario + " reais e seu cargo é Engenheiro de Software");
        }
        else if (sigla.equalsIgnoreCase("A")) {
            System.out.println(nome + " recebe " + salario + " reais e seu cargo é Analista Sistemas");
        }
        else if (sigla.equalsIgnoreCase("P")) {
            System.out.println(nome + " recebe " + salario + " reais e seu cargo é Programador");
        }
        else if (sigla.equalsIgnoreCase("W")) {
            System.out.println(nome + " recebe " + salario + " reais e seu cargo é Web-Designer");
        }
        else if (sigla.equalsIgnoreCase("G")) {
            System.out.println(nome + " recebe " + salario + " reais e seu cargo é Gerente Projetos");
        }
        else {
            System.out.println("Desculpe, não entendi");
        }
    }
}
