//2.	Maior e Menor Valor: Crie um programa que leia 10 valores inteiros em um array e imprima o maior e o menor número armazenado.

//import java.util.Arrays;

import javax.swing.JOptionPane;

public class exercicio2 {
    public static void main(String[] args) {
        int numeros[] = new int[10];
        for (int i = 0; i < numeros.length; i++) {
            int num = Integer.parseInt(JOptionPane.showInputDialog("Digite um número ("+(i+1)+" de 10)"));
            numeros[i] = num;
        }
        int maior = -999;
        int menor = 999;
        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i]>maior) {
                maior = numeros[i];
            }
            if (numeros[i]<menor) {
                menor = numeros[i];
            }
        }
        JOptionPane.showMessageDialog(null, "O menor número foi "+menor+"\nO maior número foi "+maior);
        //System.out.println("Lista NO CONSOLE:"+ Arrays.toString(numeros));
    }
}
