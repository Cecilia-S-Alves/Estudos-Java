package Exercicio2_formas;

import javax.swing.JOptionPane;

public class Retangulo extends tiposFiguras{
    double largura,altura;
    public Retangulo(int codigo, String nome, double largura, double altura) {
        super(codigo, nome);
        this.altura =altura;
        this.largura = largura;
    }
    public double getAltura() {
        return altura;
    }
    public void setAltura(double altura) {
        this.altura = altura;
    }
    public double getLargura() {
        return largura;
    }
    public void setLargura(double largura) {
        this.largura = largura;
    }
    public void calcularArea(double largura,double altura){
        double area = (largura * altura);
        JOptionPane.showMessageDialog(null,"Área do retângulo: "+area+"cm^2");
    }
}
