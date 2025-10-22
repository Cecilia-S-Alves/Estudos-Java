import java.util.Scanner;
public class Exercicio4 {
    public static void main(String[] args) {
        System.out.println("Exercicio 4 da lista");
        System.out.println("Exercicios de input");
        System.out.println();
        Scanner entrada = new Scanner(System.in);

        String nome,cargo;
        double salario;

        System.out.print("Digite teu nome: ");
        nome = entrada.nextLine();

        System.out.print("Digite teu cargo: ");
        cargo = entrada.nextLine();

        System.out.print("Digite seu salário: ");
        salario = entrada.nextDouble();

        double novoSalario;

        novoSalario = salario + (salario/100*5);

        System.out.println("Seu nome é " + nome + " do cargo " + cargo);
        System.out.println("Seu salario antigo é " + salario);
        System.out.println("Seu novo salário é de " + novoSalario + " reais.");
                    
    }
}
