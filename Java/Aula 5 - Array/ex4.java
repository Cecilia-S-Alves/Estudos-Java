//Considere o problema de registrar 10 valores inteiros. Cada valor é armazenado em uma variável interna a uma estrutura array chamada valores. Após cadastro, verificar e mostrar a quantidade de números pares e ímpares digitados.
import javax.swing.JOptionPane;
public class ex4 {
    public static void main(String[] args) {
        int[] valores = new int[10];
        int par =0, impar=0;
        for (int i = 0; i<valores.length;i++){
            valores[i] = Integer.parseInt(JOptionPane.showInputDialog("Digite um número inteiro:"));
            if (valores[i]%2 == 0) {
                par++;
            }
            else {
                impar++;
            }
        }
        JOptionPane.showMessageDialog(null,"Quanidade de números pares:     "+par+"\nQuanidade de números impares:     "+impar);
    }
}
