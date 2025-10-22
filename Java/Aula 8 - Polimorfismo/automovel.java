public class automovel extends veiculo {
    private String tipo_combustível;
    public automovel(String placa, String descricao, String marca, String modelo, String cor, int ano, int tamanho,
            int peso, String tipo_combustível) {
        super(placa, descricao, marca, modelo, cor, ano, tamanho, peso);
        this.tipo_combustível = tipo_combustível;
    }
    public String getTipo_combustível() {
        return tipo_combustível;
    }
    public void setTipo_combustível(String tipo_combustível) {
        this.tipo_combustível = tipo_combustível;
    }

}
