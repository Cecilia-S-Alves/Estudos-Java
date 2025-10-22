import javax.swing.JOptionPane;
public class questao4 {
    public static boolean validarSenha(String a){
        boolean senhaValida = true;
        if ((a.length()<4)||(a.length()>10)) {
            senhaValida = false;
        }
        //convertendo a String em uma array de char
        char[] caracteres = new char[a.length()];
        for (int index = 0; index < caracteres.length; index++) {
            caracteres[index] = a.charAt(index);
        }
        //confere se ha apenas números
        for (int i = 0; i < a.length(); i++) {
            if (caracteres[i] != '0' && caracteres[i] != '1' && caracteres[i] != '2' && caracteres[i] != '3' && caracteres[i] != '4' && caracteres[i] != '5' && caracteres[i] != '6' && caracteres[i] != '7' && caracteres[i] != '8' && caracteres[i] != '9') {
                senhaValida = false;
            }
        }
        return senhaValida;
    }
    public static void main(String[] args) {
        while (true) {
            String senha = JOptionPane.showInputDialog("Digite uma senha:");
            boolean valida = validarSenha(senha);
            if (valida == false) {
                JOptionPane.showMessageDialog(null, "Senha inválida, tente novamente");
            }
            else{
                break;
            }
        }
    
                JOptionPane.showMessageDialog(null, "Senha válida!" );
    }
}
