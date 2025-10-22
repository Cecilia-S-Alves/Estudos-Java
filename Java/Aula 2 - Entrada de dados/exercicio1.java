import java.util.Scanner;
public class exercicio1 {
    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);
        System.out.println("Exercicio 1");
        System.out.println("Exercicios de condicional");
        System.out.println();

        int num1,num2;

        System.out.println("Digite um valor: ");
        num1 = entrada.nextInt();
        System.out.println("Digite outro valor: ");
        num2 = entrada.nextInt();
        if (num1 > num2 ) {
            System.out.println("O maior numero é " + num1);
        }
        else if (num2 > num1) {
            System.out.println("O maior numero é " + num2);
        }
        else if (num1 == num2) {
            System.out.println("Os numeros sao iguais");
        }
        else {
            System.out.println("Algum erro ocorreu");
        }
    }
}