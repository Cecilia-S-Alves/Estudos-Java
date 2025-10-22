package Exercicios_lista;
//Exercício 4 – Criar um programa java contendo uma lista com 5 cores e exibir todas no final.

import java.util.ArrayList;
import javax.swing.JOptionPane;

public class ex4 {
    public static void main(String[] args) {
        ArrayList<String> cores = new ArrayList<>(5);
        for (int i = 0; i < 5; i++) {
            String cor = JOptionPane.showInputDialog("Digite a "+(i+1)+"ª cor");
            cores.add(cor);
        }
        JOptionPane.showMessageDialog(null,"Lista de cores:");
        JOptionPane.showMessageDialog(null,"1 -"+ cores.get(0)+"\n2 - "+cores.get(1)+"\n3 - "+cores.get(2)+"\n4 - "+cores.get(3)+"\n5 - "+cores.get(4));

    }

}
    
    