//Exercicio6 - Construir um programa em JAVA que contenha um método, que leia dois valores e escolha a operação matemática desejada (adição, subtração, multiplicação e divisão). Ao final exibir o resultado.
import javax.swing.JOptionPane;
public class exercicio5 {
    public static int adicao( int a, int b){
        int resultado = a + b;
        return resultado;
    }
    public static int subtracao( int a, int b){
        int resultado = a - b;
        return resultado;
    }
    public static int multiplicação( int a, int b){
        int resultado = a * b;
        return resultado;
    }
    public static int divisao( int a, int b){
        int resultado = a / b;
        return resultado;
    }
    public static void main(String[] args) {
        int valor1,valor2,total = 0,escolha = 0;
        valor1 = Integer.parseInt(JOptionPane.showInputDialog("Digite o primeiro valor(inteiro):"));
        valor2 = Integer.parseInt(JOptionPane.showInputDialog("Digite o segundo valor(inteiro):"));
        while (escolha != 5) {
            escolha = Integer.parseInt(JOptionPane.showInputDialog("Escolha a operação:\n1-     Adição\n2-     Subtração\n3-     Multiplicação\n4-     Divisão\n5-     Sair"));
            switch (escolha) {
                case 1:
                    total = adicao(valor1,valor2);
                    JOptionPane.showMessageDialog(null, "O resultado da adição é "+total);
                    break;
                case 2:
                    total = subtracao(valor1, valor2);
                    JOptionPane.showMessageDialog(null, "O resultado da subtração é "+total);
                    break;
                case 3:
                    total = multiplicação(valor1, valor2);
                    JOptionPane.showMessageDialog(null, "O resultado da multiplicação é "+total);
                    break;
                case 4:
                    total = divisao(valor1, valor2);
                    JOptionPane.showMessageDialog(null, "O resultado da divisão é "+total);
                    break;
                default:
                    JOptionPane.showMessageDialog(null,"Saindo...");
                    break;
            }
            
            
        }
    }
}

