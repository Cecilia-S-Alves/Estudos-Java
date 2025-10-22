package Exercicios_lista;
 //Exercício 5 – Criar um programa java contendo um lista com animais e exibir apenas os que têm nomes com até 5 letras.

import java.util.ArrayList;

public class ex5 {
    public static void main(String[] args) {
        ArrayList<String> animais = new ArrayList<>();
        animais.add("Gato");
        animais.add("Cachorro");
        animais.add("Peixe");
        animais.add("Pato");
        animais.add("Pássaro");
        System.out.println("Animais com menos de cinco letras");
        for (int i = 0; i < animais.size(); i++) {
            if (animais.get(i).length()<=5) {
                System.out.println(animais.get(i));
            } 
        }
    }
}
