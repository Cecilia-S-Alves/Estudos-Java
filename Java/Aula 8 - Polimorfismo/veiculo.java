public class veiculo {
    private String placa, descricao, marca, modelo, cor;
    private int ano, tamanho, peso;

    public veiculo(String placa, String descricao, String marca, String modelo, String cor, int ano, int tamanho, int peso){
        this.placa = placa;
        this.ano = ano;
        this.cor = cor;
        this.descricao = descricao;
        this.marca = marca;
        this.modelo = modelo;
        this.peso = peso;
        this.tamanho = tamanho;
    }
    public int getAno() {
        return ano;
    }
    public void setAno(int ano) {
        this.ano = ano;
    }
    public String getCor() {
        return cor;
    }
    public void setCor(String cor) {
        this.cor = cor;
    }
    public String getDescricao() {
        return descricao;
    }
    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
    public String getMarca() {
        return marca;
    }
    public void setMarca(String marca) {
        this.marca = marca;
    }
    public String getModelo() {
        return modelo;
    }
    public void setModelo(String modelo) {
        this.modelo = modelo;
    }
    public int getPeso() {
        return peso;
    }
    public void setPeso(int peso) {
        this.peso = peso;
    }
    public String getPlaca() {
        return placa;
    }
    public void setPlaca(String placa) {
        this.placa = placa;
    }
    public int getTamanho() {
        return tamanho;
    }
    public void setTamanho(int tamanho) {
        this.tamanho = tamanho;
    }
}