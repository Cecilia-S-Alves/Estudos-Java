package AEmpresa;

public class Funcionario {

    private int codigo, num_horas_trabalhadas, valor_hora;
    private String nome, sexo;

    public Funcionario(int codigo,int num_horas_trabalhadas,int valor_hora, String nome, String sexo){
        this.codigo = codigo;
        this.num_horas_trabalhadas = num_horas_trabalhadas;
        this.valor_hora = valor_hora;
        this.nome = nome;
        this.sexo = sexo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }
    public int getCodigo() {
        return codigo;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public String getNome() {
        return nome;
    }
    public void setNum_horas_trabalhadas(int num_horas_trabalhadas) {
        this.num_horas_trabalhadas = num_horas_trabalhadas;
    }
    public int getNum_horas_trabalhadas() {
        return num_horas_trabalhadas;
    }
    public void setSexo(String sexo) {
        this.sexo = sexo;
    }
    public String getSexo() {
        return sexo;
    }
    public void setValor_hora(int valor_hora) {
        this.valor_hora = valor_hora;
    }
    public int getValor_hora() {
        return valor_hora;
    }
    
    
}