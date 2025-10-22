/*Construir um programa em JAVA que contenha um método, que leia os dados de 50 funcionários. A partir dos dados de entrada: nome e salário,  verificar o total de funcionários:
Total que recebem até R$ 3.000
Total que recebe entre R$ 3000 e R$ 5000
Total que recebem mais que R$ 5000 */
import javax.swing.JOptionPane;
public class exercicio6 {
    public static int CapturaDados(){
        String nome;
        float salario = 0;
        int i = 0;
        nome = JOptionPane.showInputDialog("Digite seu nome: ");
        salario = Float.parseFloat(JOptionPane.showInputDialog("Digite o salário"));
        JOptionPane.showMessageDialog(null, nome+" recebe o salário de "+salario+" reais");
        if (salario < 3000) {
            i = 1;
        }
        else if (salario>=3000 && salario<=5000) {
            i = 2;
        }
        else{
            i =3;
        }
        return i;
    }
    public static void main(String[] args) {
        int contFuncionario = 0 , contAte3000 = 0,contEntre=0, contMais5000=0, a;
        while (contFuncionario != 50) {
            a = CapturaDados();
            contFuncionario++;
            switch (a) {
                case 1:
                    contAte3000++;
                    break;
                case 2:
                    contEntre++;
                    break;
                case 3:
                    contMais5000++;
                    break;
                default:
                    break;
            }
        }
        JOptionPane.showMessageDialog(null,"Números de funcionários:\n vistos: "+contFuncionario+"\ncom salário menor que R$ 3000,00: "+contAte3000+"\ncom salário entre R$ 3000,00  e R$ 5000,00: "+contEntre+"\ncom salário superior a R$ 5000,00: "+contMais5000);
    }
}
