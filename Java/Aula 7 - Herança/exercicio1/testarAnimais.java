package exercicio1;
public class testarAnimais {
    public static void main(String[] args) {
        Mamifero camelo = new Mamifero("Camelo", 150, 4, "amarelo", "terra", 2, "gramineas");
        camelo.dados();
        camelo.dadosMamifero();
        System.out.println("=========================================");
        Peixe tubarao = new Peixe("Tubarão", 300, 0, "Cinzento", "mar", 2, "barbatanas e cauda");
        tubarao.dados();
        tubarao.dadosPeixe();
        System.out.println("=========================================");
        Mamifero ursocanada = new Mamifero("Urso-do-Canadá", 180, 4, "vermeho", "terra", 1, "mel");
        ursocanada.dados();
        ursocanada.dadosMamifero();

}
}