//cecília da silva alves, 18/03/25 -- 1ª Avaliação de Programação orientada a objeto
// Questão 4 -- Banco
import java.util.Scanner;
public class questao4 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        Scanner input = new Scanner(System.in);
        //importe do Scanner -- entrada para valores númericos e input para valors em string
        String nome;
        int numeroConta,quantidadeClientes,clientes=0;
        double saldoMedio,valorCredito;
        //declaração de variáveis
        System.out.println("Para quantos clientes deseja conceder o crédito especial?");
        quantidadeClientes = entrada.nextInt();
        while (clientes<quantidadeClientes) {
            System.out.println("-------------------------------------");
            System.out.println("Qual é o nome do cliente?");
            nome = input.nextLine();
            System.out.println("Qual é o número da conta de "+nome+"?");
            numeroConta = entrada.nextInt();
            System.out.println("Trabalhando na conta: "+numeroConta);
            System.out.println("Qual foi o saldo médio de "+nome+" no último ano?");
            saldoMedio = entrada.nextDouble();
            clientes++;
            if (saldoMedio>=0 && saldoMedio<=2000) {
               System.out.println(nome+" não possui saldo para crédito");
            }
            else if (saldoMedio>=2001 && saldoMedio<=4000) {
                valorCredito = (saldoMedio/100) * 5;
                System.out.println(nome +" ganhou um valor de "+valorCredito+" reais de crédito, equivalentes a 5% do saldo médio");
            }
            else if (saldoMedio>=4001 && saldoMedio<=6000) {
                valorCredito = (saldoMedio/100) * 10;
                System.out.println(nome +" ganhou um valor de "+valorCredito+" reais de crédito, equivalentes a 10% do saldo médio");
            }
            else if (saldoMedio>6000) {
                valorCredito = (saldoMedio/100) * 15;
                System.out.println(nome +" ganhou um valor de "+valorCredito+" reais de crédito, equivalentes a 15% do saldo médio");
            }
            else{
                System.out.println("Valor inválido");
            }
            //estrutura de repetição que verifca o saldo medo e atribui o credito de acordo
        }
    }
}
