//Exercicio 1, lista 3, repetição
/* 1) Escrever um programa que leia nome, disciplina e duas notas dos 30 alunos de um curso. Após calcular a média final e verificar sua situação: 
	Alunos Reprovados (média < 5)
   Alunos em Recuperação (média >= 5 e média < 7)
	Alunos Aprovados (média >= 7) */

import java.util.Scanner;
public class exercicio5 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        double nota1,nota2,media;
        int contaluno,contreprovado = 0,contrecuperacao = 0,contapravados = 0;
        contaluno = 0;
        while (contaluno<30) {
            System.out.println("-----------------------");
            System.out.println("nota 1:");
            nota1 = entrada.nextDouble();
            System.out.println("nota 2:");
            nota2 = entrada.nextDouble();
            media = (nota1 + nota2)/2;
            contaluno = contaluno + 1;
            if (media<5) {
                contreprovado = contreprovado+1;                
            }
            else if (media >= 5 && media < 7) {
                contrecuperacao = contrecuperacao + 1;
            }
            else if (media >= 7) {
                contapravados = contapravados + 1;
            }

        }
        System.out.println("alunos vistos: "+ contaluno);
        System.out.println("alunos aprovados: " +contapravados);
        System.out.println("alunos em recuperação: "+ contrecuperacao);
        System.out.println("alunos reprovados: "+ contreprovado);
    }
}
