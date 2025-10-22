package Exercicio2_formas;

import javax.swing.JOptionPane;

public class Triangulo extends tiposFiguras {
    double base, altura;
    public Triangulo(int codigo, String nome, double base, double altura) {
        super(codigo, nome);
        this.altura = altura;
        this.base = base;
    }
    public double getAltura() {
        return altura;
    }
    public void setAltura(double altura) {
        this.altura = altura;
    }
    public double getBase() {
        return base;
    }
    public void setBase(double base) {
        this.base = base;
    }
    public void calcularArea(double base,double altura){
        double area = (base * altura)/2;
        JOptionPane.showMessageDialog(null,"Área do triângulo: "+area+"cm^2");
    }
}
