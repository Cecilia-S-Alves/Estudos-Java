package Exercicio1_universidade;

import javax.swing.JOptionPane;

public class Cursos {
     int codigo;
     int cargaHoraria;
     String titulo, nome_instrutor;
     double valorbase;

    public Cursos(int codigo,String titulo,String nome_instrutor,int cargaHoraria,double valorbase){
        this.titulo = titulo;
        this.cargaHoraria = cargaHoraria;
        this.codigo = codigo;
        this.nome_instrutor = nome_instrutor;
        this.valorbase = valorbase;
    }
    public void setCargaHoraria(int cargaHoraria) {
        this.cargaHoraria = cargaHoraria;
    }
    public int getCargaHoraria() {
        return cargaHoraria;
    }
    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }
    public int getCodigo() {
        return codigo;
    }
    public void setNome_instrutor(String nome_instrutor) {
        this.nome_instrutor = nome_instrutor;
    }
    public String getNome_instrutor() {
        return nome_instrutor;
    }
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
    public String getTitulo() {
        return titulo;
    }
    public void setValorbase(double valorbase) {
        this.valorbase = valorbase;
    }
    public double getValorbase() {
        return valorbase;
    }
    
    public void cadastrarInformacoesPai(){
        codigo = Integer.parseInt(JOptionPane.showInputDialog("Digite o código: "));
        titulo = JOptionPane.showInputDialog("Digite o título:");
        nome_instrutor = JOptionPane.showInputDialog("Digite o nome do instrutor:");
        cargaHoraria = Integer.parseInt(JOptionPane.showInputDialog("Digite a carga horário (em horas): "));
        valorbase = Double.parseDouble(JOptionPane.showInputDialog("Digite o valor base:"));
        
    }
}
