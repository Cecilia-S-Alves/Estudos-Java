import java.util.Scanner;
public class exercicio2 {
    public static void main(String[] args) {
        System.out.println("Exercicio 2");
        System.out.println("Exercicios de condicional");
        System.out.println();
        Scanner entrada = new Scanner(System.in);
        double val1,val2,val3;

        System.out.println("Digite o primeiro valor: ");
        val1 = entrada.nextDouble();
        System.out.println("Digite o segundo valor: ");
        val2 = entrada.nextDouble();
        System.out.println("Digite o terceiro valor: ");
        val3 = entrada.nextDouble();

        if (val1 > val2 && val3>val2) {
            System.out.println("compre o segundo produto");
        }
        else if (val2>val1 && val3>val1) {
            System.out.println("compre o primeiro produto");
        }
        else if (val1>val3 && val2>val3) {
            System.out.println("compre o terceiro produto");
        }
    }
}
