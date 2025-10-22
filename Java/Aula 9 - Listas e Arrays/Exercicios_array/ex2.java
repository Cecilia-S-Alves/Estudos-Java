package Exercicios_array;
 //Exercício 2 – Criar um programa java contendo um array com animais e exibir apenas os que têm nomes com até 5 letras.

public class ex2 {
    public static void main(String[] args) {
        String[] animais = {"Gato","Cachorro","Peixe","Pato","Pássaro"};
        System.out.println("Animais com menos de cinco letras");
        for (int i = 0; i < animais.length; i++) {
            if (animais[i].length()<=5) {
                System.out.println(animais[i]);
            } 
        }
    }
}
