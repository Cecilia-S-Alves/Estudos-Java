package exercicio2;

public class Transporte {
    private String descricao;
    private String tamanho;
    private int peso;

    public Transporte(String descricao, String tamanho, int peso){
        this.descricao = descricao;
        this.tamanho = tamanho;
        this.peso = peso;
    }

    public String getDescricao() {
        return descricao;
    }
    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getTamanho() {
        return tamanho;
    }
    public void setTamanho(String tamanho) {
        this.tamanho = tamanho;
    }

    public int getPeso() {
        return peso;
    }
    public void setPeso(int peso) {
        this.peso = peso;
    }

    public void dados(){
        System.out.println("Descrição: "+ descricao);
        System.out.println("Tamanho: "+ tamanho);
        System.out.println("peso: "+ peso);

    }
}
