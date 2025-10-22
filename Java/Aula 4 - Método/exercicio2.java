//Exercicio2 - Construir um programa em JAVA que contenha um método que leia peso e altura de uma pessoa. Após calcule e mostre o seu IMC, de acordo com a fórmula:   IMC = peso / (altura * altura) 
import javax.swing.JOptionPane;
public class exercicio2 {
    public static float imc(){
        float peso,altura, valorimc;
        peso = Float.parseFloat(JOptionPane.showInputDialog("Digite o seu peso(kg):"));
        altura = Float.parseFloat(JOptionPane.showInputDialog("Digite a sua altura(m):"));
        valorimc = peso/(altura*altura);
        return valorimc;}
    public static void main(String[] args) {
        float valorimc = imc();
        JOptionPane.showMessageDialog(null, "Seu IMC é "+valorimc);}}