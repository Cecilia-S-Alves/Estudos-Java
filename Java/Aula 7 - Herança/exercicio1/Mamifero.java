package exercicio1;
public class Mamifero extends Animal {
    private String alimento;
    public Mamifero(String nome, float comprimento, int numeroDePatas, String cor, String ambiente,
  float velocidadeMedia, String alimento) {
        super(nome, comprimento, numeroDePatas, cor, ambiente, velocidadeMedia);
        this.alimento = alimento;
    }
    public String getAlimento() {
        return alimento;
    }
    public void setAlimento(String alimento) {
        this.alimento = alimento;
    }
    public void dadosMamifero(){
        System.out.println("alimento: " + alimento);
    }
    public static void main(String[] args) {
        Mamifero animais = new Mamifero("Gato", 70, 4, "frajola", "terra", 15, "pequenos roedores");
        animais.dados();
        animais.dadosMamifero();

    }
}
