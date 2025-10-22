//Construir um programa JAVA que contenha um método que leia 02 arrays com A e B com 5 números inteiros. Após criar um novo array R (10) com a união dos valores dos arrays  A e B.
import javax.swing.JOptionPane;
public class ex8 {
    public static int[] Juntar(int[] a, int[] b) {
        int[] c = new int[10];

        for (int i = 0; i < 5; i++) {
            c[i] = a[i];
        }
        for (int i = 0; i < 5; i++) {
            c[5 + i] = b[i];
        }
        return c;
    }
    public static int[] preencher(int[] a){
        for (int i = 0; i<a.length; i++){
            a[i] = Integer.parseInt(JOptionPane.showInputDialog("Digite  o "+(i+1)+"° valor:"));
        }
        return a;
    }
    public static void main(String[] args) {
        int[] lista = new int[5];
        int[] lista2 = new int[5];
        int[] lista3 = new int[10];
        lista = preencher(lista);
        lista2 = preencher(lista2);
        lista3 = Juntar(lista, lista2);
        for (int i = 0; i<lista3.length; i++){
            JOptionPane.showMessageDialog(null,(i+1)+"° valor: "+ lista3[i] );
        }
        
    }
}
