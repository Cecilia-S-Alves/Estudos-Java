package exercicio2;

public class Terrestre extends Transporte {
    private int numRodas;

    public Terrestre(String descricao, String tamanho, int peso, int numRodas ) {
        super(descricao, tamanho, peso);
        this.numRodas = numRodas;  
    }
    
    public int getNumRodas() {
        return numRodas;
    }
    public void setNumRodas(int numRodas) {
        this.numRodas = numRodas;
    }

    public void dadosTerrestre(){
        System.out.println("Número de rodas: "+numRodas);
    }
    
}
