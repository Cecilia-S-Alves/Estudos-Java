import java.util.Scanner;
public class exercicio4 {
    public static void main(String[] args) {
        System.out.println("Exercicio 4");
        System.out.println("Exercicios de condicional");
        System.out.println();
        Scanner entrada = new Scanner(System.in);

        int dia;
        System.out.println("digite o numero de um dia da semana: ");    
        dia = entrada.nextInt();

        switch (dia) {
            case 1:
                System.out.println("domingo");
                break;
            case 2:
                System.out.println("Segunda");
                break;
            case 3:
                System.out.println("terça");
                break;
            case 4:
                System.out.println("quarta");
                break; 
            case 5:
                System.out.println("quinta");
                break;
            case 6:
                System.out.println("sexta");
                break;
            case 7:
                System.out.println("sabado");
                break;
            default:
                System.out.println("algo deu errado");
                break;
        }
    }   
}
