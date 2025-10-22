package Exercicio2_formas;

import javax.swing.JOptionPane;

public class Controle {
    public static void main(String[] args) {
        int aux = 1;
        while (aux == 1) {
            JOptionPane.showMessageDialog(null,"********Calculadora de área*******");
            int opcao = Integer.parseInt(JOptionPane.showInputDialog("Escolha a figura:\n1-Triângulo\n2-Retângulo\n3-Quadrado\n4-Círculo\n5-Sair"));
            if (opcao == 5) {
                JOptionPane.showMessageDialog(null,"Encerrando Programa...");
                aux = 0;
                break;
            }
            int codigo = Integer.parseInt(JOptionPane.showInputDialog("Digite o código: "));
            String nome = JOptionPane.showInputDialog("Digite o nome: ");
            if (opcao ==1) {
                double base = Double.parseDouble(JOptionPane.showInputDialog("base"));
                double altura = Double.parseDouble(JOptionPane.showInputDialog("altura"));
                Triangulo figura = new Triangulo(codigo, nome, base, altura);
                figura.calcularArea(base, altura);
            }
             else if (opcao ==2) {
                double largura = Double.parseDouble(JOptionPane.showInputDialog("largura"));
                double altura = Double.parseDouble(JOptionPane.showInputDialog("altura"));
                Retangulo figura = new Retangulo(codigo, nome, largura, altura);
                figura.calcularArea(largura, altura);
            }
             else if (opcao ==3) {
                double lado = Double.parseDouble(JOptionPane.showInputDialog("lado"));
                Quadrado figura = new Quadrado(codigo, nome, lado);
                figura.calcularArea(lado);
            }
            else if (opcao ==4) {
                double raio = Double.parseDouble(JOptionPane.showInputDialog("raio"));
                circulo figura = new circulo(codigo, nome, raio);
                figura.calcularArea(raio);
            }
  
        }
        
    }
}
