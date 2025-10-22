package AEmpresa;

import javax.swing.JOptionPane;

public class Engenheiro extends Funcionario {
    private int num_crea; 
    private String especializacao;
    public Engenheiro(int codigo, int num_horas_trabalhadas, int valor_hora, String nome, String sexo, String especializacao, int num_crea) {
            super(codigo, num_horas_trabalhadas, valor_hora, nome, sexo);
            this.especializacao = especializacao;
            this.num_crea = num_crea;
        }
        public void setEspecializacao(String especializacao) {
            this.especializacao = especializacao;
        }
        public String getEspecializacao() {
            return especializacao;
        }
        public void setNum_crea(int num_crea) {
            this.num_crea = num_crea;
        }
        public int getNum_crea() {
            return num_crea;
        }
    public void CalcularSalario(int h_trabalhadas, int valor){
        double bonus, salario, salario_final;
        salario = h_trabalhadas * valor;
        bonus = 0.05 * salario;
        salario_final = salario + bonus;
        JOptionPane.showMessageDialog(null,"***********Salário**********\nR$ "+salario_final);
    }
}
