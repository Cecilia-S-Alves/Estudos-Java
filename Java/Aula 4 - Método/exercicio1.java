/* Construir um programa em JAVA que contenha um método, que leia nome e idade de um atleta e verifique em qual categoria ele pertence:
Idade		Classificação
0..10		 escreva (‘categoria Infantil’);
11..17		 escreva (‘categoria Juvenil’);
18..30 		 escreva (‘categoria Adulto’); */
import javax.swing.JOptionPane;
public class exercicio1 {
    public static void main(String[] args) {
        verificar();
        System.exit(0);
    }
    public static void verificar(){
        String nome;
        int idade;
        nome = JOptionPane.showInputDialog("Nome:");
        idade = Integer.parseInt(JOptionPane.showInputDialog("Idade:"));
        if (idade>0 && idade<=10) {
            JOptionPane.showMessageDialog(null, nome+ ", sua categoria é infantil."); 
        }
        else if (idade>=11 && idade<=17) {
            JOptionPane.showMessageDialog(null, nome+ ", sua categoria é Juvenil.");
        }
        else if (idade>=18 && idade<=30) {
            JOptionPane.showMessageDialog(null, nome+ ", sua categoria é Adulto.");
        }
        else{
            JOptionPane.showMessageDialog(null, nome+ ", você não tem categoria");
        }
        
        
    }
}
