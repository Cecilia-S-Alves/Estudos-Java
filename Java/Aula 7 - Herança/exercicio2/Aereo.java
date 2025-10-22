package exercicio2;

public class Aereo extends Transporte {

    private int numPassageiros;
    public Aereo(String descricao, String tamanho, int peso, int numPassageiros) {
        super(descricao, tamanho, peso);
        this.numPassageiros = numPassageiros;
    }
    public int getNumPassageiros() {
        return numPassageiros;
    }
    public void setNumPassageiros(int numPassageiros) {
        this.numPassageiros = numPassageiros;
    }

    public void dadosAereo(){
        System.out.println("Número de passageiros: "+ numPassageiros);
    }
}
