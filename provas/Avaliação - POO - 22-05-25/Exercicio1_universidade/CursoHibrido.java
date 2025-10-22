package Exercicio1_universidade;

import javax.swing.JOptionPane;

public class CursoHibrido extends Cursos {
    int dias_semana,nraulas;
    public CursoHibrido(int codigo, String titulo, String nome_instrutor, int cargaHoraria, double valorbase, int dias_semana, int nraulas) {
        super(codigo, titulo, nome_instrutor, cargaHoraria, valorbase);
        this.dias_semana = dias_semana;
        this.nraulas = nraulas;
    }
    public int getDias_semana() {
        return dias_semana;
    }
    public void setDias_semana(int dias_semana) {
        this.dias_semana = dias_semana;
    }
    public int getNraulas() {
        return nraulas;
    }
    public void setNraulas(int nraulas) {
        this.nraulas = nraulas;
    }
     public CursoHibrido cadastrarInformacoesHibrido(){
        super.cadastrarInformacoesPai();
        dias_semana = Integer.parseInt(JOptionPane.showInputDialog("Digite a quantidade de dias na semana: "));
        nraulas = Integer.parseInt(JOptionPane.showInputDialog("Digite o número de aulas na semana: "));
        CursoHibrido cursoescolhido = new CursoHibrido(codigo, titulo, nome_instrutor,cargaHoraria,valorbase, dias_semana, nraulas);
        return cursoescolhido;
    }
    public void calcularCustosCursosHibrido(CursoHibrido cursoescolhido){
        double custocurso = cursoescolhido.valorbase + (cursoescolhido.valorbase * 0.15);
        JOptionPane.showMessageDialog(null,"Calculando custo do curso Hibrido...");
        JOptionPane.showMessageDialog(null,"O custo do curso é de "+custocurso+" Reais");
    }
    public void mostrarInformacoesHibrido(CursoHibrido cursoescolhido){
        JOptionPane.showMessageDialog(null,"----------Informações--------\nTipo:    Curso Hibrido\nCodigo:   "+cursoescolhido.codigo+"\nTítulo:  "+cursoescolhido.titulo+"\nNome do instrutor:   "+cursoescolhido.nome_instrutor+"\nCarga horária:   "+cursoescolhido.cargaHoraria+"\nValor base:    "+cursoescolhido.valorbase+"\nDias na semana:    "+cursoescolhido.dias_semana+"\nNúmero de aulas     "+cursoescolhido.nraulas);
    }

    
}
