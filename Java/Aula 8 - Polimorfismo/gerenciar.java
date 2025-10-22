import javax.swing.JOptionPane;

public class gerenciar {
    public void list(){
        int data = Integer.parseInt(JOptionPane.showInputDialog("Digite a data da operação: "));
        int hora = Integer.parseInt(JOptionPane.showInputDialog("Digite a hora da operação:"));
        String motivo = JOptionPane.showInputDialog("Diite o motivo da visita: ");
        float valor = Float.parseFloat(JOptionPane.showInputDialog("Digite o valor pago: "));
        System.out.println("Data:   "+data+"\nHorário:  "+hora+"\nMotivo:   "+motivo+"\nPreço:  R$ "+valor);
    }
    public void ajust(){
        float tempo = Float.parseFloat(JOptionPane.showInputDialog("Digite o tempo que levou para fazer a operação"));
        String descricao = JOptionPane.showInputDialog("Descreva a operação: ");
        float valor = Float.parseFloat(JOptionPane.showInputDialog("Digite o valor pago: "));
        System.out.println("\n===================AJUSTES================Tempo:   "+tempo+"\nDetalhes:  "+descricao+"\nPreço:  R$ "+valor);
    }
    public void clean(){
        float tempo = Float.parseFloat(JOptionPane.showInputDialog("Digite o tempo que levou para fazer a operação"));
        String descricao = JOptionPane.showInputDialog("Descreva a operação: ");
        float valor = Float.parseFloat(JOptionPane.showInputDialog("Digite o valor pago: "));
        System.out.println("\n===================LIMPEZA================\nTempo:   "+tempo+"\nDetalhes:  "+descricao+"\nPreço:  R$ "+valor);
    }
    public void abas(){
        float tempo = Float.parseFloat(JOptionPane.showInputDialog("Digite o tempo que levou para fazer a operação"));
        String descricao = JOptionPane.showInputDialog("Descreva a operação: ");
        float valor = Float.parseFloat(JOptionPane.showInputDialog("Digite o valor pago: "));
        System.out.println("\n===================================\nTempo:   "+tempo+"\nDetalhes:  "+descricao+"\nPreço:  R$ "+valor);
    }
}
