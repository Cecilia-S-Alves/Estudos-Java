//5.	Média dos Valores: Crie um programa que armazene 5 notas em um array, calcule a média e informe quais notas estão acima da média.

import java.util.ArrayList;
import javax.swing.JOptionPane;

public class exercicio5 {
    public static void main(String[] args) {
        double notas[] = new double[5];
        for (int i = 0; i < notas.length; i++) {
            double nota = Double.parseDouble(JOptionPane.showInputDialog("Digite suas notas ("+(i+1)+" de 5)"));
            notas[i] = nota;
        }
        double Soma = 0;
        for (int i = 0; i < notas.length; i++) {
            Soma += notas[i];
        }
        double media = Soma/notas.length;
        ArrayList<Double> notasAcima = new ArrayList<>();
        for (int i = 0; i < notas.length; i++) {
            if (notas[i]>media) {
                notasAcima.add(notas[i]);
            }
        }
        JOptionPane.showMessageDialog(null, "Sua média foi "+media+"\nSuas notas acima de sua média ("+media+") foram "+notasAcima.toString());
    }
}
