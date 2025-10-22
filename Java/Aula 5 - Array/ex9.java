//Descubra (consultando bibliografia de referência) como utilizar esta operação para copiar os valores da variável numeros para a variável copia, e construa um programa java para exemplificar.
import javax.swing.JOptionPane;
public class ex9 {
    public static void main(String[] args) {
        int[] numeros = new int[10];
        int[] copia = new int[10];
        for (int i = 0; i<numeros.length;i++){
            numeros[i]= Integer.parseInt(JOptionPane.showInputDialog("Digite o "+(i+1)+"° número:"));
        }
        System.arraycopy( numeros,0,copia, 0, 10);
        JOptionPane.showMessageDialog(null,"Os números copiados são "+copia[0]+", "+copia[1]+", "+copia[2]+", "+copia[3]+", "+copia[4]+", "+copia[5]+", "+copia[6]+", "+copia[7]+", "+copia[8]+", "+copia[9]+". ");
    }   

}
