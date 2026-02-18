package NivelFacil;

public class ifEelse {
    public static void main(String[] args) {

        /*
        *If and Else - Condições
        * Objetivo: Passar o ninja de nível de acordo com o número de missões
         */

        String nome = "Naruto Uzumaki";
        int idade = 16;
        boolean hokage = false;
        short numeroDeMissoes = 22;

        //Se a condição for verdadeira, faça isso, senão
        if (numeroDeMissoes <= 10 && idade > 15) {
            System.out.println("Naruto está pronto para passar de nível!");
        } else if (numeroDeMissoes >=20) {
            System.out.println("Nivel super elevado!");
    } else {
            System.out.println("O Naruto não completou o número de missões ou idade mínima!");
        }
    }

}
