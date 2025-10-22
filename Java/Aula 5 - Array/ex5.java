//5) Construir um programa JAVA que contenha um método que recebe como parâmetro um array de números inteiros e retorna o  maior número existente no array.
import javax.swing.JOptionPane;
public class ex5 {
    public static int Maior  (int a []){
        int mais = 0;
        
        for (int i=0;i<a.length;i++){
            if (a[i]>mais) {
                    mais = a[i];
            }
        }
        return mais;
    }
    public static void main(String[] args) {
        int numeros [] = new int[10];
        for (int i = 0; i <numeros.length;i++){
            numeros[i] = Integer.parseInt(JOptionPane.showInputDialog("Digite o "+(i+1)+"° número:"));
        }
        int mais = Maior(numeros);
        JOptionPane.showMessageDialog(null,"O maior número da lista é o "+mais);
    }
}
