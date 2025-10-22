//3.	Inverter um Array: Crie um programa que contenha um array com 5 elementos e inverta a ordem dos elementos, exibindo o array original e o invertido.

import java.util.Arrays;
import javax.swing.JOptionPane;

public class exercicio3 {
    public static void main(String[] args) {
        String normal[] = new String[5];
        for (int i = 0; i < normal.length; i++) {
            String e = JOptionPane.showInputDialog("Digite algo ("+(i+1)+" de 5)");
            normal[i] = e;
        }
        String invertida[] = new String[5];
        for (int i = 0; i < invertida.length; i++) {
            invertida[i] = normal[4-i];
        }
        JOptionPane.showMessageDialog(null, "Sua lista normal é "+Arrays.toString(normal)+"\nSua lista invertida é "+Arrays.toString(invertida));
    }
}
