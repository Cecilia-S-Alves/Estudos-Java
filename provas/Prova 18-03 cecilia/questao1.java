//cecília da silva alves, 18/03/25 -- 1ª Avaliação de Programação orientada a objeto
// Questão 1 -- Eleição
import java.util.Scanner;
public class questao1 {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        //importe scanner
        int VotosJose = 0, VotosMaria = 0, VotosBranco = 0, i = 0;
        //declaração variáveis
        while (i != 4) {
            System.out.println("Menu de Opções:\n1 - Candidato José\n2 - Candidata Maria\n3 - Branco\n4 - Encerrar Eleição");
            i = entrada.nextInt();
            //Menu dentro da estrutura de repetição
            if (i == 1) {
                VotosJose++;
            }
            else if (i == 2) {
                VotosMaria++;
            }
            else if (i == 3) {
                VotosBranco++;
            }
            else if (i == 4) {
                System.out.println("Encerrando...");
            }
            else{
                System.out.println("Opção inválida, voto anulado.");
                VotosBranco++;
            }
            //verificação do número inserido e contagem de votos
        }
        System.out.println("Fim da Eleição!\n--------------------------------------------");
        System.out.println("Total de votos do Candidato José: " + VotosJose);
        System.out.println("Total de votos da Candidata Maria: " + VotosMaria);
        System.out.println("Total de votos em branco ou nulos: " + VotosBranco);
        System.out.println("--------------------------------------------");
        //exibe os dados
        if (VotosJose > VotosMaria) {
            System.out.println("O candidato José venceu com "+VotosJose+" Votos.");
        }
        else if (VotosJose < VotosMaria) {
            System.out.println("A candidata Maria venceu com "+VotosMaria+" Votos.");
        }
        else if (VotosJose == VotosMaria) {
            System.out.println("Houve um empate entre os dois candidatos!");
        }
        else{
            System.out.println("Dados inconclusivos.");
        }
        //exibe quem ganhou

    }
}