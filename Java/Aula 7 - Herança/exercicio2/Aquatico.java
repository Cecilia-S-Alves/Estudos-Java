package exercicio2;

public class Aquatico extends Transporte {

    private int altura;
    public Aquatico(String descricao, String tamanho, int peso,int altura) {
        super(descricao, tamanho, peso);
        this.altura = altura;
    }
    public int getAltura() {
        return altura;
    }
    public void setAltura(int altura) {
        this.altura = altura;
    }
    public void dadosAquatico(){
        System.out.println("Altura: "+altura+"cm");
    }
    
}
