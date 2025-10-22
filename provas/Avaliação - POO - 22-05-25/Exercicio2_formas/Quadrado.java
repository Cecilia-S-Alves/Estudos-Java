package Exercicio2_formas;

import javax.swing.JOptionPane;

public class Quadrado extends tiposFiguras{
    double lado;
    public Quadrado(int codigo, String nome, double lado) {
        super(codigo, nome);
        this.lado = lado;
    }
    public double getLado() {
        return lado;
    }
    public void setLado(double lado) {
        this.lado = lado;
    }
    public void calcularArea(double lado){
        double area = (lado*lado);
        JOptionPane.showMessageDialog(null,"Área do quadrado: "+area+"cm^2");
    }
}
