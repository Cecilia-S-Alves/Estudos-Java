//1.	Soma dos Elementos de um Array: Crie um programa que leia 10 números inteiros e armazene em um array. Depois, calcule e exiba a soma de todos os números.

import javax.swing.JOptionPane;

public class exercicio1 {
    public static void main(String[] args) {
        int numeros[] = new int[10];
        for (int i = 0; i < numeros.length; i++) {
            int num = Integer.parseInt(JOptionPane.showInputDialog("Digite um número ("+(i+1)+" de 10)"));
            numeros[i] = num;
        }
        int soma = 0;
        for (int i = 0; i < numeros.length; i++) {
            soma+=numeros[i];
        }
        JOptionPane.showMessageDialog(null, "Soma total: "+soma);
    }
}