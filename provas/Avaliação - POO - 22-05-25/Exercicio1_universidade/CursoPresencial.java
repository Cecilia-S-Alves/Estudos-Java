package Exercicio1_universidade;

import javax.swing.JOptionPane;

public class CursoPresencial extends Cursos {
     String sala;
     int capacidade;
    public CursoPresencial(int codigo, String titulo, String nome_instrutor, int cargaHoraria, double valorbase, String sala, int capacidade) {
        super(codigo, titulo, nome_instrutor, cargaHoraria, valorbase);
        this.capacidade = capacidade;
        this.sala = sala;
    }
    public int getCapacidade() {
        return capacidade;
    }
    public void setCapacidade(int capacidade) {
        this.capacidade = capacidade;
    }
    public String getSala() {
        return sala;
    }
    public void setSala(String sala) {
        this.sala = sala;
    }
    public CursoPresencial cadastrarInformacoesPresencial(){
        super.cadastrarInformacoesPai();
        sala = JOptionPane.showInputDialog("Digite a sala: ");
        capacidade = Integer.parseInt(JOptionPane.showInputDialog("Digite a capacidade da sala: "));
        CursoPresencial cursoescolhido = new CursoPresencial(codigo, titulo, nome_instrutor,cargaHoraria,valorbase, sala, capacidade);
        return cursoescolhido;
    }
    public void calcularCustosCursosPresencial(CursoPresencial cursoescolhido){
        double custocurso = cursoescolhido.valorbase + (cursoescolhido.valorbase * 0.25);
        JOptionPane.showMessageDialog(null,"Calculando custo do curso presencial...");
        JOptionPane.showMessageDialog(null,"O custo do curso é de "+custocurso+" Reais");
    }
    public void mostrarInformacoesPresencial(CursoPresencial cursoescolhido){
        JOptionPane.showMessageDialog(null,"----------Informações--------\nTipo:    Curso presencial\nCodigo:   "+cursoescolhido.codigo+"\nTítulo:  "+cursoescolhido.titulo+"\nNome do instrutor:   "+cursoescolhido.nome_instrutor+"\nCarga horária:   "+cursoescolhido.cargaHoraria+"\nValor base:    "+cursoescolhido.valorbase+"\nSala:    "+cursoescolhido.sala+"\nCapacidade     "+cursoescolhido.capacidade);
    }

}
