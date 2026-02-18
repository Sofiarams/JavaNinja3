package NivelIntermediario;

public class HxH {
    String nome;
    int idade;
    String objetivo;

    //Criar um metodo público personalizado

    /*
    * O metodo VOID nao retorna valor nenhum
     */
    public void AuraAtivada() {
        System.out.println("Meu nome é " + nome + " e tenho AURA!");

        /*
         * O metodo STRING obrigatoriamente tem q retornar uma sting
         */
    }
    public String EuSouUmCacador() {
        return "Oi eu tenho uma carta de caçador!";
    }

    /*
    *Metodo int retorna um int
     */
    public int anosParaFazerAProva (int idadeMinimaCacador) {
        return idadeMinimaCacador - idade;
    }
}
