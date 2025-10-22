import java.util.Scanner;
public class exercicio5 {
    public static void main(String[] args) {
        System.out.println("Exercicio 5");
        System.out.println("Exercicios de condicional");
        System.out.println();
        Scanner entrada = new Scanner(System.in);
        double salarioBruto, aumento, novosalario;
        int percentualAumento;
        percentualAumento = 0;

        System.out.println("Digite seu salario: ");
        salarioBruto = entrada.nextDouble();

        if (salarioBruto <= 280) {
            percentualAumento = 20;   
        }
        else if (salarioBruto>280 && salarioBruto<=700) {
            percentualAumento = 15;
        }
        else if (salarioBruto>700 && salarioBruto<=1500) {
            percentualAumento = 10;
        }
        else if ( salarioBruto<1500){
            percentualAumento = 5;
        }
        else{
            System.out.println("algo deu errado");
        }
        aumento = (salarioBruto/100)*percentualAumento; 
        novosalario = salarioBruto+aumento;
        System.out.println("O salário antes do reajuste: "+ salarioBruto);
        System.out.println("O percentual de aumento aplicado: "+percentualAumento+"%");
        System.out.println("O valor do aumento: "+ aumento);
        System.out.println("O novo salário, após o aumento: "+ novosalario);
    }
}
