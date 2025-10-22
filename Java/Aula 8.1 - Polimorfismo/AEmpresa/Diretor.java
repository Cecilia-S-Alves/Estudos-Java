package AEmpresa;

import javax.swing.JOptionPane;

public class Diretor extends Funcionario {
    private String area_gestao;
    public Diretor(int codigo, int num_horas_trabalhadas, int valor_hora, String nome, String sexo, String area_gestao) {
        super(codigo, num_horas_trabalhadas, valor_hora, nome, sexo);
        this.area_gestao = area_gestao;
    }
    public void setArea_gestao(String area_gestao) {
        this.area_gestao = area_gestao;
    }
    public String getArea_gestao() {
        return area_gestao;
    }
    public void CalcularSalario(int h_trabalhadas, int valor){
        double bonus, salario, salario_final;
        salario = h_trabalhadas * valor;
        bonus = 0.02 * salario;
        salario_final = salario + bonus;
        JOptionPane.showMessageDialog(null,"***********Salário**********\nR$ "+salario_final);
    }
}
