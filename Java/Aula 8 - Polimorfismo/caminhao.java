public class caminhao extends veiculo{
    private String classificacao;
    public caminhao(String placa, String descricao, String marca, String modelo, String cor, int ano, int tamanho,
            int peso, String classificacao) {
        super(placa, descricao, marca, modelo, cor, ano, tamanho, peso);
        this.classificacao = classificacao;
    }
    public String getClassificacao() {
        return classificacao;
    }
    public void setClassificacao(String classificacao) {
        this.classificacao = classificacao;
    }
}
