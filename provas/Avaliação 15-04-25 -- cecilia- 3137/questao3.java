import javax.swing.JOptionPane;
public class questao3 {
    public static int totalPares(int[]a){
        int countpares= 0;
        for (int i = 0; i<a.length;i++){
            if ((a[i]%2)==0) {
                countpares++;
            }
        }
        return countpares;
    }
    public static int maiorValor(int[]a){
         int maior = 0;
         for (int i = 0; i < a.length; i++) {
            if (a[i]>maior) {
            maior = a[i];
         }
         }
         return maior;
    }
    public static int totalIguais(int[]a){
        int countigual = 0;
        for (int i = 0; i < a.length; i++) {
           for (int index = 0; index < a.length; index++) {
             if (index != i) {
                if (a[index] == a[i]) {
                    countigual++;
                    break;
                }
             }
           }
        }
        return countigual;
        }
        
   
    public static void main(String[] args) {
        int[] lista = new int[10];
        for (int i = 0; i < lista.length; i++) {
            lista[i] = Integer.parseInt(JOptionPane.showInputDialog("Digite o "+(i+1)+"° valor:"));
        }
        int pares = totalPares(lista);
        int maior = maiorValor(lista);
        int igual = totalIguais(lista);
        JOptionPane.showMessageDialog(null, "Números de pares:      "+pares+"\nMaior número:      "+maior+"\nTotal de números iguais        "+igual);

    }
    
}
