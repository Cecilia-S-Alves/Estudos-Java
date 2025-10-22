package Exercicio1_universidade;

import javax.swing.JOptionPane;

public class CursoOnline extends Cursos {
    String plataforma;
    int tempo_duracao;
    public CursoOnline(int codigo, String titulo, String nome_instrutor, int cargaHoraria, double valorbase, String plataforma, int tempo_duracao) {
        super(codigo, titulo, nome_instrutor, cargaHoraria, valorbase);
        this.tempo_duracao = tempo_duracao;
        this.plataforma = plataforma;
    }
    public String getPlataforma() {
        return plataforma;
    }
    public void setPlataforma(String plataforma) {
        this.plataforma = plataforma;
    }
    public int getTempo_duracao() {
        return tempo_duracao;
    }
    public void setTempo_duracao(int tempo_duracao) {
        this.tempo_duracao = tempo_duracao;
    }
    public CursoOnline cadastrarInformacoesOnline(){
        super.cadastrarInformacoesPai();
        plataforma = JOptionPane.showInputDialog("Digite a Plataforma: ");
        tempo_duracao = Integer.parseInt(JOptionPane.showInputDialog("Digite o tempo de duração das aulas"));
        CursoOnline cursoescolhido = new CursoOnline(codigo, titulo, nome_instrutor,cargaHoraria,valorbase, plataforma, tempo_duracao);
        return cursoescolhido;
    }
    public void calcularCustosCursosOnline(CursoOnline cursoescolhido){
        double custocurso = cursoescolhido.valorbase + (cursoescolhido.valorbase * 0.10);
        JOptionPane.showMessageDialog(null,"Calculando custo do curso Online...");
        JOptionPane.showMessageDialog(null,"O custo do curso é de "+custocurso+" Reais");
    }
    public void mostrarInformacoesOnline(CursoOnline cursoescolhido){
        JOptionPane.showMessageDialog(null,"----------Informações--------\nTipo:    Curso Online\nCodigo:   "+cursoescolhido.codigo+"\nTítulo:  "+cursoescolhido.titulo+"\nNome do instrutor:   "+cursoescolhido.nome_instrutor+"\nCarga horária:   "+cursoescolhido.cargaHoraria+"\nValor base:    "+cursoescolhido.valorbase+"\nPlataforma:    "+cursoescolhido.plataforma+"\nDuração das aulas:     "+cursoescolhido.tempo_duracao);
    }

    
}
