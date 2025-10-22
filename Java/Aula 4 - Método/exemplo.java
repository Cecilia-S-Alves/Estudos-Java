import javax.swing.JOptionPane;
public class exemplo {
    public static void main(String[] args) {
        cadastrar();
        System.exit(0);
     }
    public static void cadastrar(){
        String nome;
        int idade;
        nome = JOptionPane.showInputDialog("Nome: ");
        idade = Integer.parseInt(JOptionPane.showInputDialog("Idade: "));
        if (idade>=18) {
            JOptionPane.showMessageDialog(null,nome+" é maior de idade");
        }
        else {
            JOptionPane.showMessageDialog(null, nome+ " é menor de idade");
        }
    }
    
}
