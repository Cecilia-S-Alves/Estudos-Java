//Exercicio 1, lista 2, condicionais e repetição
/* Escrever um algoritmo para ler o nome de um aluno e a sigla do curso e verificar:
		Sigla			Curso
		ADM 		      Administração
		DIR			Direito
		CEX			Comércio Exterior */
import java.util.Scanner;
public class exercicio1 {

    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);
        String nome,sigla;

        System.out.println("Digite seu nome:");
        nome = entrada.nextLine();
        System.out.println("Digite a sigla do seu curso: ");
        sigla = entrada.nextLine();

        if (sigla.equals("")) {
            System.out.println("Entrada vazia!");
        }
        else if (sigla.equalsIgnoreCase("ADM")) {
            System.out.println(nome + ", seu curso é Administração");
        }
        else if (sigla.equalsIgnoreCase("DIR")) {
            System.out.println(nome + ", seu curso é Direito");
        }
        else if (sigla.equalsIgnoreCase("CEX")) {
            System.out.println(nome + ", seu curso é Comércio Exterior");
        }
        else {
            System.out.println("Desculpe, não entendi");
        }

    }
}