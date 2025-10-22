package Exercicios_array;
//Exercício 1 – Criar um programa java contendo um array com 5 cores e exibir todas no final.

import javax.swing.JOptionPane;

public class ex1 {
    public static void main(String[] args) {
        String[] cores = new String[5];
        for (int i = 0; i < cores.length; i++) {
           String cor = JOptionPane.showInputDialog("Digite a "+(i+1)+"ª cor:");
           cores[i] = cor;
        }
        JOptionPane.showMessageDialog(null,"---Cores---\nCor 1:  "+cores[0]+"\nCor 2:  "+cores[1]+"\nCor 3:  "+cores[2]+"\nCor 4:  "+cores[3]+"\nCor 5:  "+cores[4]);
    }
}