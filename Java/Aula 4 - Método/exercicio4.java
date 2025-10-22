/* Exercicio4 - Construir um programa em JAVA que contenha um método, que leia nome e estado civil de uma pessoa e verificar a classificação:
Sigla	Estado Civil
S			Solteiro 
C			Casado 	
V			Viúvo 
D			Divorciado */
import javax.swing.JOptionPane;
public class exercicio4 {
    public static void estadoCivil(){
        String nome, estciv;
        nome = JOptionPane.showInputDialog("Digite seu nome");
        estciv = JOptionPane.showInputDialog("Digite seu estado civil\nS    solteiro\nC    casado\nV    Viúvo\nD    Divorciado").toLowerCase();
        if ("s".equals(estciv)) {
            JOptionPane.showMessageDialog(null,nome+", seu estado civil é solteiro");
        }
        else if ("c".equals(estciv)) {
            JOptionPane.showMessageDialog(null,nome+", seu estado civil é casado");
        }
        else if ("v".equals(estciv)) {
            JOptionPane.showMessageDialog(null,nome+", seu estado civil é viúvo");
        }
        else if ("d".equals(estciv)) {
            JOptionPane.showMessageDialog(null,nome+", seu estado civil é divorciado");
        }
        else{
            JOptionPane.showMessageDialog(null,nome+", digite corretamente");
        }
    }
    public static void main(String[] args) {
        estadoCivil();
        System.exit(0);
    }

}
