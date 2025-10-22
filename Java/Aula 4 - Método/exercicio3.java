/* Exercicio3 - Construir um programa em JAVA que contenha um método, que leia nome e média final de um aluno e verifique sua situação:
	Média < 5            – Situação Reprovado
  		Média entre 5 e 7  – Situação Recuperação
  		Média >= 7          – Situação Aprovado */
import javax.swing.JOptionPane;

public class exercicio3 {
    public static float media(float a, float b){
        float valormedia;
        valormedia = (a+b)/2;
        return valormedia;
    }
    public static void main(String[] args) {
        float nota1,nota2,valormedia;
        String nome;
        nome = JOptionPane.showInputDialog("Digite seu nome:");
        nota1 = Float.parseFloat(JOptionPane.showInputDialog("Primeira nota"));
        nota2 = Float.parseFloat(JOptionPane.showInputDialog("Segunda nota"));
        valormedia = media(nota2, nota1);
        if (valormedia<5) {
            JOptionPane.showMessageDialog(null, nome+", você foi reprovado");
        }
        else if (valormedia>=5 && valormedia<=7) {
            JOptionPane.showMessageDialog(null, nome+", você está em recuperação");
        }
        else if (valormedia>=7) {
            JOptionPane.showMessageDialog(null, nome+", você foi aprovado");
        }
    }}
