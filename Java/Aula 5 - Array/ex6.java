//) Construir um programa JAVA que contenha um método que leia dois array A e B com 10 elementos inteiros. Após, gerar um novo array C resultante da soma dos elementos do array A + B.
import javax.swing.JOptionPane;
public class ex6 {
    public static int [] Somar(int x[],int y[]){
        int[]  z = new int[10];
        for (int i = 0; i<x.length;i++){
            z[i]= x[i] + y[i];
        }
        return z;
    }
    public static void main(String[] args) {
        int[] A = new int[10];
        int[] B = new int[10];

        for (int i = 0; i<A.length;i++){
            A[i]= Integer.parseInt(JOptionPane.showInputDialog("Digite o "+(i+1)+"° número da lista A:"));
        }
        for (int i = 0; i<B.length;i++){
            B[i]= Integer.parseInt(JOptionPane.showInputDialog("Digite o "+(i+1)+"° número da lista B:"));
        }

        int[] C = Somar(A, B);
            JOptionPane.showMessageDialog(null,"Os números somados são, respectivamente, "+C[0]+", "+C[1]+", "+C[2]+", "+C[3]+", "+C[4]+", "+C[5]+", "+C[6]+", "+C[7]+", "+C[8]+", "+C[9]+". ");

    }
}
