//Exercicio 2, lista 3, repetição
/* 2) Escrever um algoritmo para cadastrar dados de 50 alunos de uma Escola: nome do aluno e a sigla do curso e verificar o total alunos em cada curso:
		Sigla			Curso
		INF		      	Informática
		MEC			Mecatrônica
		ELE			Eletrônica
		DES			Design */
import java.util.Scanner;
public class exercicio6 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int contaluno = 0,continf = 0,contmec = 0,contele = 0,contdes = 0;
        String curso;
        while (contaluno<50) {
            System.out.println("-----------------------");
            System.out.println("Digite o curso: ");
            curso = entrada.nextLine();
            contaluno +=1;
            if (curso.equalsIgnoreCase("inf")) {
                continf+=1;
            }
            else if(curso.equalsIgnoreCase("mec")){
                contmec+=1;
            }
            else if (curso.equalsIgnoreCase("ele")) {
                contele+=1;                
            }
            else if (curso.equalsIgnoreCase("des")) {
                contdes+=1;
            }
        }
        System.out.println("=====================");
        System.out.println("Total de alunos vistos: "+contaluno);
        System.out.println("Alunos do curso de informática: "+continf);
        System.out.println("Alunos do curso de mecatrônica: "+contmec);
        System.out.println("Alunos do curso de eletrônica: "+contele);
        System.out.println("Alunos do curso d design: "+contdes);
    }
}
