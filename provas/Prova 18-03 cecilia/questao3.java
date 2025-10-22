//cecília da silva alves, 18/03/25 -- 1ª Avaliação de Programação orientada a objeto
// Questão 3 -- temperatura
import java.util.Scanner;
public class questao3 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        //importe de scanner
        double Celsius =0,Kelvin=0,Reaumur=0,Fahrenheit=0;
        int i=0;
        //declaração de variáveis
        System.out.println("Digite a temperatura em Celsius: ");
        Celsius = entrada.nextDouble();
        while (i != 4) {
            System.out.println("Menu de Opções:\n1 - Graus F (Fahrenheit)\n2 - Graus K (Kelvin)\n3 - Graus RE (Réaumur)\n4 - Encerrar programa");
            i = entrada.nextInt();
            //Menu dentro da estrutura de repetição
            if (i == 1) {
                Fahrenheit = Celsius*1.8+32;
                System.out.println(Celsius+"°C em Fahrenheit é "+Fahrenheit+"°F");
            }
            else if (i == 2) {
                Kelvin=Celsius + 273.15;
                //obs.: fórmula passada na folha de avaliação
                System.out.println(Celsius+"°C em Kelvin é "+Kelvin+"K");
            }
            else if (i == 3) {
                Reaumur = Celsius*0.8;
                System.out.println(Celsius+"°C em Réaumur é "+Reaumur+"°RE");
            }
            else if (i == 4) {
                System.out.println("Saindo...");
            }
            else{
                System.out.println("Opção inválida.");
            }
            //verificação da opção escolhida e a fórmula
        }
    }
}
