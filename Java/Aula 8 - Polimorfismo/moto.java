public class moto extends veiculo{
    private int tamanho_rodas;
    public moto(String placa, String descricao, String marca, String modelo, String cor, int ano, int tamanho,
            int peso, int tamanho_rodas) {
        super(placa, descricao, marca, modelo, cor, ano, tamanho, peso);
        this.tamanho_rodas = tamanho_rodas;
    }
    public int getTamanho_rodas() {
        return tamanho_rodas;
    }
    public void setTamanho_rodas(int tamanho_rodas) {
        this.tamanho_rodas = tamanho_rodas;
    }
    public cadastrar()
    
}