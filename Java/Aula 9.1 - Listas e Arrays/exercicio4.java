//4.	Contar Números Pares: Crie um programa que contenha um array com 20 números inteiros aleatórios entre 1 e 100 e conte quantos são pares.

import javax.swing.JOptionPane;

public class exercicio4 {
    public static void main(String[] args) {
        int numeros[] = new int[20];
        for (int i = 0; i < numeros.length; i++) {
            int num = Integer.parseInt(JOptionPane.showInputDialog("Digite um número ("+(i+1)+" de 20)"));
            numeros[i] = num;
        }
        int numpares = 0;
        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i]%2==0) {
                numpares+=1;
            }
        }
        JOptionPane.showMessageDialog(null, "Total de números pares: "+ numpares);
    }
}
