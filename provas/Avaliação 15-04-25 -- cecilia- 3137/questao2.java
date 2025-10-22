dimport javax.swing.JOptionPane;
public class questao2 {
    public static void main(String[] args) {
        int [][] matriz = new int[3][3];
        //array para guardar os numeros digitados para comparar depois 
        int[] numerosdigitados = new int[9];
        int a = 0;
        
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                matriz[i][j] = Integer.parseInt(JOptionPane.showInputDialog("digite um valor:"));
                //comparação
                for (int index = 0; index < numerosdigitados.length; index++) {
                    if (numerosdigitados[index] == matriz[i][j]) {
                        JOptionPane.showMessageDialog(null, "O número digitado ("+numerosdigitados[index]+") é repetido");
                        break;
                    }
                }
                numerosdigitados[a] = matriz[i][j];
                a++;
            }
        }
        
        
        
    }
}
