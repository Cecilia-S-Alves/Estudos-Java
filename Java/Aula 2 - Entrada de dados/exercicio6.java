import java.util.Scanner;
public class exercicio6 {
    public static void main(String[] args) {
        System.out.println("Exercicio 6");
        System.out.println("Exercicios de condicional");
        System.out.println();
        Scanner entrada = new Scanner(System.in);

        double salarioBruto,valorHora,valorDesconto,Inss,valorFinal;
        int horas;

        System.out.println("Quantas oras voce voce trabalha?");
        horas = entrada.nextInt();
        System.out.println("Quanto voce ganha por hora?");
        valorHora = entrada.nextDouble();

        salarioBruto = horas*valorHora;
        Inss = salarioBruto/10;
        if (salarioBruto <= 900) {
            valorDesconto = 0;
        }
        else if (salarioBruto<=1500) {
            valorDesconto = (salarioBruto/100)*5;
        }
        

    }
}
