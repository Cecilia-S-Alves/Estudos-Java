package Exercicio2_formas;

import javax.swing.JOptionPane;

public class circulo extends tiposFiguras {
    double raio;
    public circulo(int codigo, String nome, double raio) {
        super(codigo, nome);
        this.raio = raio;
    }
    public double getRaio() {
        return raio;
    }
    public void setRaio(double raio) {
        this.raio = raio;
    }
    public void calcularArea(double raio){
        double area = (raio*raio)*3.1415;
        JOptionPane.showMessageDialog(null,"Área do círculo: "+area+"cm^2");
    }
}
