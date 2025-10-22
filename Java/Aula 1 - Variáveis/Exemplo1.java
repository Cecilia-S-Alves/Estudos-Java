public class Exemplo1 {

    public static void main(String[] args) {
        System.out.println("Exemplo 1");
        System.out.println("conversor de temperatura");
        float c,f,k;
        c=20;

        //calculo formulas
        f = (float) (c * 1.8 + 32);
        k = c + 273;

        System.out.println("Temperatura em Fahrenheit " + f);
        System.out.println("temperatura em kelvin " + k);
    }
}