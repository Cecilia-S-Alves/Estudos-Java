import javax.swing.JOptionPane;
public class questao1 {

    public static void main(String[] args) {
        int[][] matriz = new int[3][2];
        for (int i =0; i<3;i++){
            for (int j = 0; j <2; j++) {
                matriz[i][j] = Integer.parseInt(JOptionPane.showInputDialog("digite o valor:"));
            }
        }
        Double soma = 0.0;
        for (int i =0; i<3;i++){
            for (int j = 0; j <2; j++) {
                soma = soma + matriz[i][j];
            }
        }
        Double media = soma/6;
        JOptionPane.showMessageDialog(null,"O valor da média da matriz é: "+ media);
        
    }
}