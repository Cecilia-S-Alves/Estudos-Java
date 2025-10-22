//cecília da silva alves, 18/03/25 -- 1ª Avaliação de Programação orientada a objeto
// Questão 2 -- idades
import java.util.Scanner;
public class questao2 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        Scanner input = new Scanner(System.in);
        //importe do Scanner -- entrada para valores inteiros e input para valors em string
        String nome;
        int idade = 0,bercario =0,infantil=0,fundamental1=0,fundamental2=0,ensinoMedio=0,alunos=0,quantidadeAlunos=0;
        //declaração de variáveis
        System.out.println("Quantos alunos deseja cadastrar?");
        quantidadeAlunos = entrada.nextInt();
        while (alunos<quantidadeAlunos) {
            System.out.println("Qual é o nome do aluno?");
            nome = input.nextLine();
            System.out.println("Classificando: "+nome);
            System.out.println("Qual é a idade de "+nome+"?");
            idade = entrada.nextInt();
            alunos++;
            if (idade>=0 && idade<=3) {
                bercario++;
                System.out.println("Berçário");
            }
            else if (idade>= 4 && idade<=7) {
                infantil++;
                System.out.println("Infantil");
            }
            else if (idade>=8 && idade<=10) {
                fundamental1++;
                System.out.println("Fundamental I");
            }
            else if (idade>=11 && idade<=14) {
                fundamental2++;
                System.out.println("Fundamental II");
            }
            else if (idade>15) {
                ensinoMedio++;
                System.out.println("Ensino médio");
            }
            else{
                System.out.println("Valor inválido");
            }
            //vericação das idades
        }
        System.out.println("---------------------");
        System.out.println("Total de alunos no Berçário: " +bercario);
        System.out.println("Total de alunos no Infantil: " +infantil);
        System.out.println("Total de alunos no Fundamental I: " +fundamental1);
        System.out.println("Total de alunos no Fundamental II: " +fundamental2);
        System.out.println("Total de alunos no Ensino médio: " +ensinoMedio);
        //exibe informações

    }
}
