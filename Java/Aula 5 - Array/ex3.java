//Considere o problema de registrar 10 valores inteiros (positivos e negativos). Cada valor é armazenado em uma variável interna a uma estrutura array chamada números. Após cadastro, verificar e mostrar a quantidade de números positivos e negativos digitados.
import javax.swing.JOptionPane;
public class ex3 {
    public static void main(String[] args) {
        int[] numeros = new int[10];
        int numneg =0, numpos=0, numneu =0, i=0;
        while (i<numeros.length) {
            
            numeros[i] = Integer.parseInt(JOptionPane.showInputDialog("Digite um número inteiro:"));
            if (numeros[i]>0) {
                numpos++;
            }
            else if (numeros[i]<0) {
                numneg++;
            }
            else{
                numneu++;
            }
            i++;
        }
        JOptionPane.showMessageDialog(null,"Quanidade de números positivos:     "+numpos+"\nQuanidade de números negativos:     "+numneg+"\nQuanidade de números nulos:     "+numneu);
    }
}
