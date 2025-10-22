package AEmpresa;

import javax.swing.JOptionPane;

public class Secretario extends Funcionario{
    private String categoria, setor;
    public Secretario(int codigo, int num_horas_trabalhadas, int valor_hora, String nome, String sexo, String categoria, String setor ) {
        super(codigo, num_horas_trabalhadas, valor_hora, nome, sexo);
       this.categoria = categoria;
       this.setor = setor;
    }
    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }
    public String getCategoria() {
        return categoria;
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
        bonus = 0.05 * salario;
        salario_final = salario + bonus;
        JOptionPane.showMessageDialog(null,"***********Salário**********\nR$ "+salario_final);
    }
}
