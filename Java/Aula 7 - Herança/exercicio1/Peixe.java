package exercicio1;
public class Peixe extends Animal {
    private String caracteristica;

    public Peixe(String nome, float comprimento, int numeroDePatas, String cor, String ambiente, float velocidadeMedia,String caracteristica) {
        super(nome, comprimento, numeroDePatas, cor, ambiente, velocidadeMedia);
        this.caracteristica = caracteristica;
    }
    public String getCaracteristica() {
        return caracteristica;
    }
    public void setCaracteristica(String caracteristica) {
        this.caracteristica = caracteristica;
    }
    public void dadosPeixe(){
        System.out.println("caracteristica: " + caracteristica);
    }
    public static void main(String[] args) {
        Peixe animais = new Peixe("Atum", 100, 0, "azul", "água", 12,"brilhante");
        animais.dados();
        animais.dadosPeixe();
    }
}
