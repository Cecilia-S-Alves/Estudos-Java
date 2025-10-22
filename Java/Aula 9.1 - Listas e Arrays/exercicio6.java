//6.	Cadastro de Nomes - Crie um programa que Crie um ArrayList(String) para armazenar nomes. Permita que o usuário adicione nomes até digitar “sair”. Em seguida, exiba todos os nomes cadastrados.

import java.util.ArrayList;

import javax.swing.JOptionPane;

public class exercicio6 {
    public static void main(String[] args) {
        ArrayList<String> Nomes = new ArrayList<>();
        while (true) {
            String nome = JOptionPane.showInputDialog("Digite os nomes\n (Digite 'Sair' para sair)");
            
            if (nome.equalsIgnoreCase("sair")) {
                JOptionPane.showMessageDialog(null, "Concluindo...");
                break;
            }
            else{
               Nomes.add(nome); 
            }
        }
        JOptionPane.showMessageDialog(null, "Os nomes cadastrados foram:\n"+Nomes.toString());
    }
}
