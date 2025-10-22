//Uma clinica deseja controlar seus médicos. Construir um programa JAVA que considere o problema de registrar os nomes dos medicos, nomes das suas especialidades em Arrays (separadas). Após a leitura, imprimir os médicos e especialidades cadastradas.
import javax.swing.JOptionPane;
public class ex2 {
    public static void main(String[] args) {
        String[] medicos = new String[3];
        String[] especialidade = new String[medicos.length];
        for (int i = 0;i<medicos.length;i++){
            medicos[i] = JOptionPane.showInputDialog("Digite o nome do médico:");
            especialidade[i] = JOptionPane.showInputDialog("Digite o nome da especialidade:");
        }
        for (int i =0; i<medicos.length;i++){
            JOptionPane.showMessageDialog(null,"Médico:       "+medicos[i]+"\nEspecialidade:       "+especialidade[i]);
        }

    }
}
