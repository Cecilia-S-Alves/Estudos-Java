//Exercício 6 – Criar um programa java contendo uma lista com frutas e verificar se "Banana" está presente nele.
package Exercicios_lista;

import java.util.ArrayList;

import javax.swing.JOptionPane;

public class ex6 {
    public static void main(String[] args) {
        ArrayList<String> frutas = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            String fru = JOptionPane.showInputDialog("Escreva a fruta "+(i+1)).toLowerCase();
            frutas.add(fru);
        }
        if (frutas.contains("banana")) {
            JOptionPane.showMessageDialog(null, "Banana encontrada");
        }
        else{
            JOptionPane.showMessageDialog(null, "Banana não foi encontrada");
        }
    }
}
