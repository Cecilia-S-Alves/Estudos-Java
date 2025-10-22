//Considere o problema de registrar 10 valores string (correspondente ao nome de pessoas). Cada valor é armazenado em uma variável interna a uma estrutura array chamada pessoas. Após cadastro, verificar e mostrar se o nome de uma pessoa informada pelo usuário se encontra ou não na array cadastrada.
import javax.swing.JOptionPane;
public class ex8 {
    public static void main(String[] args) {
        String[] pessoas = new String[10];
        boolean achado = false;
        for (int i = 0; i<pessoas.length;i++){
            pessoas[i]= JOptionPane.showInputDialog("Digite o "+(i+1)+"° nome:");
        }
        String procurado = JOptionPane.showInputDialog("Digite o nome que deseja pesquisar:");
        for (int i = 0; i<pessoas.length;i++){
            if (pessoas[i].equalsIgnoreCase(procurado)) {
                achado = true;
                break;
            }
        }
        if (achado == true) {
            JOptionPane.showMessageDialog(null,"O nome foi encontrado");
        }
        else{
            JOptionPane.showMessageDialog(null,"O nome não foi encontrado");
        }
    }
}
