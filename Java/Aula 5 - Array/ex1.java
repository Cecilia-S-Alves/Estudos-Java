//Uma indústria deseja controlar as temperaturas de uma máquina. Considere o problema de registrar as temperaturas diárias de uma máquina, correspondente ao ano (365 dias) de operação da máquina. O valor de cada dia é armazenado em uma variável interna a uma estrutura array conhecida pela variável-apontador temperatura. 
import javax.swing.JOptionPane;
public class ex1 {
    public static void main(String[] args) {
        int[] temperatura = new int [365];
        for (int i =0; i < 365;i++){
            temperatura[i] = Integer.parseInt(JOptionPane.showInputDialog("Digite a temperatura do dia "+(i+1)+": "));
        }
        for(int a=0;a<temperatura.length;a++){
            JOptionPane.showMessageDialog(null,"Dia "+(a+1)+": "+temperatura[a]+"°C");
        }
    }
}