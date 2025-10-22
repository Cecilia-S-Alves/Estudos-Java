import java.util.Scanner;
public class exercicio3 {
    public static void main(String[] args) {
        System.out.println("Exercicio 3");
        System.out.println("Exercicios de condicional");
        System.out.println();

        Scanner entrada = new Scanner(System.in);
        double n1,n2;

        System.out.println("Digite a primeira nota: ");
        n1 = entrada.nextDouble();
        System.out.println("Digite a segunda nota: ");
        n2 = entrada.nextDouble();

        double media = (n1+n2)/2;

        if (media == 10) {
            System.out.println("Aprovado com Distinção");
        }
        else if (media >= 7) {
            System.out.println("Aprovado");
        }
        else if (media<7){
            System.out.println("reprovado");
        }
        else {
            System.out.println("Algo deu errado");
        }

    }
}
