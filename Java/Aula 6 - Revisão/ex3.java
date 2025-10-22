//Construir um programa JAVA que contenha um método que recebe como parâmetro um array de 10 números inteiros e mostre somente os valores pares digitados.
import javax.swing.JOptionPane;
public class ex3 {
    public static int[] Verificar(int a[]){
        int[] pares = new int[10];
        for (int i = 0; i<a.length;i++){
            if (a[i]%2 == 0) {
                pares[i] = a[i];
            }
        }
        return pares;
    }
    public static void main(String[] args) {
        
    }
}
