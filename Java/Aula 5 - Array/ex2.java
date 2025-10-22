//Considere uma aplicação que solicite uma seqüência de números inteiros positivos para o usuário, e informe o maior e o menor deles. A seqüência não pode conter mais do que 10 números. Internamente, a aplicação deverá armazenar os números fornecidos pelo usuário em um array apontado pela variável numeros. Somente depois que o usuário fornecer todos os valores, a aplicação deverá determinar os resultados e apresentá-los para o usuário.
import javax.swing.JOptionPane;
public class ex2 {
    public static void main(String[] args) {
        int[] numeros = new int[10];
        int maior = 0, menor = 999;
        for (int i = 0; i < numeros.length;i++){
            numeros[i] = Integer.parseInt(JOptionPane.showInputDialog("Digite um valor: "));
            if ( numeros[i]>maior) {
                maior = numeros[i];
            }
            if (numeros[i]<menor) {
                menor = numeros[i];
            }
        }
        JOptionPane.showMessageDialog(null, "O menor número foi "+menor+"\nO maior número foi "+maior);
    }
}
