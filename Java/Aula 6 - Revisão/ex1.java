//Uma indústria deseja controlar seus funcionários. Construir um programa JAVA  que considere o problema de registrar os nomes dos funcionários, seus respectivos cargos e salários em Arrays (separadas). Após a leitura, imprimir os funcionários, cargos e salários cadastrados.
import javax.swing.JOptionPane;
public class ex1 {
    public static void main(String[] args) {
        String[] funcionarios = new String[3];
        String[] cargos = new String[funcionarios.length];
        double[] salarios = new double[funcionarios.length];
        for (int i = 0;i<funcionarios.length;i++){
            funcionarios[i] = JOptionPane.showInputDialog("Digite o nome do funcionário:");
            cargos[i] = JOptionPane.showInputDialog("Digite o nome do cargo:");
            salarios[i] = Double.parseDouble(JOptionPane.showInputDialog("Digite o salário:")) ;
        }
        for (int i =0; i<funcionarios.length;i++){
            JOptionPane.showMessageDialog(null,"Nome:       "+funcionarios[i]+"\nCargo:       "+cargos[i]+"\nSalário:       "+salarios[i]+"Reais.");
        }

    }
}