package Exercicios_array;
//Exercício 3 – Criar um programa java contendo um array com frutas e verificar se "Banana" está presente nele.

import javax.swing.JOptionPane;

public class ex3 {
    public static void main(String[] args) {
        String[] frutas = new String[5];
        for (int i = 0; i < frutas.length; i++) {
            String fru = JOptionPane.showInputDialog("Escreva a fruta "+(i+1)).toLowerCase();
            frutas[i]=fru;
        }
        boolean encontrado = false;
        for (int i = 0; i < frutas.length; i++) {
            if (frutas[i].equals("banana")) {
                encontrado = true;
            }
        }
        if (encontrado == true) {
            JOptionPane.showMessageDialog(null, "Banana encontrada");
        }
        else{
            JOptionPane.showMessageDialog(null, "Banana não foi encontrada");
        }
    }
}


