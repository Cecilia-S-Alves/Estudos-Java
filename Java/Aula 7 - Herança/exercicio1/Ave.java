package exercicio1;
public class Ave extends Animal {
    private String CorDasPenas;
    public Ave(String nome, float comprimento, int numeroDePatas, String cor, String ambiente, float velocidadeMedia, String CorDasPenas ) {
        super(nome, comprimento, numeroDePatas, cor, ambiente, velocidadeMedia);
        this.CorDasPenas = CorDasPenas;
    }
    public String getCorDasPenas() {
        return CorDasPenas;
    }
    public void setCorDasPenas(String corDasPenas) {
        CorDasPenas = corDasPenas;
    }
    public void dadosAves(){
        System.out.println("Cor das penas: "+ CorDasPenas);
    }
    public static void main(String[] args) {
        Ave passarinho = new Ave("calopsita", 30, 2, "cinza e amarelo", "ar", 10, "Amarelo");
        passarinho.dados();
        passarinho.dadosAves();
    }
    
}
