package AEmpresa;

import javax.swing.JOptionPane;

public class Gerente extends Funcionario {
    private String setor;
    public Gerente(int codigo, int num_horas_trabalhadas, int valor_hora, String nome, String sexo, String setor) {
        super(codigo, num_horas_trabalhadas, valor_hora, nome, sexo);
        this.setor = setor;
    }
    public void setSetor(String setor) {
        this.setor = setor;
    }
    public String getSetor() {
        return setor;
    }
    public void CalcularSalario(int h_trabalhadas, int valor){
        double bonus, salario, salario_final;
        salario = h_trabalhadas * valor;
        bonus = 0.02 * salario;
        salario_final = salario + bonus;
        JOptionPane.showMessageDialog(null,"***********Salário**********\nR$ "+salario_final);
    }
}
