package AEmpresa;

import javax.swing.JOptionPane;
public class Cadastro {
    public static void main(String[] args) {
        int opcao;
        opcao = Integer.parseInt(JOptionPane.showInputDialog("------------Cadastro-----------\n1- Engenheiro\n2- Diretor\n3- Secretário\n4- Gerente"));
        int codigo = Integer.parseInt(JOptionPane.showInputDialog("Código: "));
        int horas_trabalhadas = Integer.parseInt(JOptionPane.showInputDialog("Horas Trabalhadas: "));
        int valor = Integer.parseInt(JOptionPane.showInputDialog("Valor da hora: "));
        String nome = JOptionPane.showInputDialog("Nome: ");
        String sexo = JOptionPane.showInputDialog("Sexo: ");
        if (opcao == 1) {
            String espe = JOptionPane.showInputDialog("Especialização: ");
            int num_crea = Integer.parseInt(JOptionPane.showInputDialog("Número CREA"));
            Engenheiro Funcionarioescolhido = new Engenheiro( codigo, horas_trabalhadas,valor,nome ,sexo, espe, num_crea);
            Funcionarioescolhido.CalcularSalario(horas_trabalhadas, valor);
        }
        else if (opcao == 2) {
            String area = JOptionPane.showInputDialog("Área de gestão: ");
            Diretor Funcionarioescolhido = new Diretor(codigo, horas_trabalhadas, valor,nome, sexo,area );
            Funcionarioescolhido.CalcularSalario(horas_trabalhadas, valor);
        }
        else if (opcao == 3){
            String categoria = JOptionPane.showInputDialog("Categoria: ");
            String setor = JOptionPane.showInputDialog("Setor: ");
            Secretario Funcionarioescolhido = new Secretario(codigo, horas_trabalhadas, valor, nome, sexo, categoria, setor);
            Funcionarioescolhido.CalcularSalario(horas_trabalhadas, valor);
        }
        else if (opcao == 4) {
            String setor = JOptionPane.showInputDialog("Setor: ");
            Gerente Funcionarioescolhido = new Gerente(codigo, horas_trabalhadas, valor, nome, sexo, setor);
            Funcionarioescolhido.CalcularSalario(horas_trabalhadas, valor);
        }
        
        
    }
}
