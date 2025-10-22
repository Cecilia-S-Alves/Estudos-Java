package Exercicio1_universidade;

import javax.swing.JOptionPane;

public class Controle {
    public static void main(String[] args) {
        int aux = 1;
        while (aux == 1) {
            JOptionPane.showMessageDialog(null, "*******Gerenciar cursos*******");
            int opcao =  Integer.parseInt(JOptionPane.showInputDialog("-------Menu------\n1-Curso Presencial\n2-Curso Online\n3-Curso Híbrido\n4-Sair do programa"));
            if (opcao == 4) {
                JOptionPane.showMessageDialog(null,"Encerrando programa...");
                aux = 0;
                break;
            }
            else if (opcao ==1) {
                JOptionPane.showMessageDialog(null,"Vamos cadastrar um curso presncial primeiro");
                CursoPresencial cursoPresencial = new CursoPresencial(1, null, null, 1, 1, null, 1);
                CursoPresencial cursoescolhido = cursoPresencial.cadastrarInformacoesPresencial();
                int aux1 = 1;
                while (aux1 == 1) {
                    int opcao1 =  Integer.parseInt(JOptionPane.showInputDialog("-------Menu curso presencial------\n1-Calcular custo do curso \n2-Mostrar informações\n3-Selecionar outro curso"));
                    if (opcao1 == 1) {
                       cursoescolhido.calcularCustosCursosPresencial(cursoescolhido);
                    }
                    else if (opcao1 == 2) {
                        cursoescolhido.mostrarInformacoesPresencial(cursoescolhido);
                    }
                    else if (opcao1 == 3) {
                        JOptionPane.showMessageDialog(null,"Selecionar outro curso");
                        break;
                    }
                    else{
                        JOptionPane.showMessageDialog(null,"Escolha uma opção válida"); 
                    }
                }
            }
            else if (opcao ==2) {
                JOptionPane.showMessageDialog(null,"Vamos cadastrar um curso online primeiro");
                CursoOnline cursoOnline = new CursoOnline(1, null, null, 1, 1, null, 1);
                CursoOnline cursoescolhido = cursoOnline.cadastrarInformacoesOnline();
                int aux1 = 1;
                while (aux1 == 1) {
                    int opcao1 =  Integer.parseInt(JOptionPane.showInputDialog("-------Menu curso Online------\n1-Calcular custo do curso \n2-Mostrar informações\n3-Selecionar outro curso"));
                    if (opcao1 == 1) {
                       cursoescolhido.calcularCustosCursosOnline(cursoescolhido);
                    }
                    else if (opcao1 == 2) {
                        cursoescolhido.mostrarInformacoesOnline(cursoescolhido);
                    }
                    else if (opcao1 == 3) {
                        JOptionPane.showMessageDialog(null,"Selecionar outro curso");
                        break;
                    }
                    else{
                        JOptionPane.showMessageDialog(null,"Escolha uma opção válida"); 
                    }
                }
            }
            else if (opcao ==3) {
                JOptionPane.showMessageDialog(null,"Vamos cadastrar um curso híbrido primeiro");
                CursoHibrido cursoHibrido = new CursoHibrido(1, null, null, 1, 1, 1, 1);
                CursoHibrido cursoescolhido = cursoHibrido.cadastrarInformacoesHibrido();
                int aux1 = 1;
                while (aux1 == 1) {
                    int opcao1 =  Integer.parseInt(JOptionPane.showInputDialog("-------Menu curso Online------\n1-Calcular custo do curso \n2-Mostrar informações\n3-Selecionar outro curso"));
                    if (opcao1 == 1) {
                       cursoescolhido.calcularCustosCursosHibrido(cursoescolhido);
                    }
                    else if (opcao1 == 2) {
                        cursoescolhido.mostrarInformacoesHibrido(cursoescolhido);
                    }
                    else if (opcao1 == 3) {
                        JOptionPane.showMessageDialog(null,"Selecionar outro curso");
                        break;
                    }
                    else{
                        JOptionPane.showMessageDialog(null,"Escolha uma opção válida"); 
                    }
                }
            }
        }
    }
}
