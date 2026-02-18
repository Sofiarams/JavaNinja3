package Desafios;

public class NinjaD3 {
    String nome;
    int idade;
    String missao;
    String NivelDeDificuldade;
    String StatusMissao;

    public void MostrarInformacoes(){
        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade + " anos");
        System.out.println("Missão: " + missao);
        System.out.println("Dificuldade: " + NivelDeDificuldade);
        System.out.println("Status da Missão: " + StatusMissao);
    }
}
