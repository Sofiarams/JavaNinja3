package NivelFacil;

public class Ternarios {
    public static void main(String[] args) {

        /*
         * Ternários: São maneiras de reduzir o código
         * variável: (Condição) ? valorSeVerdadeiro : valorSeFalso;
         */

        short numeroDeMissoes = 9;
        String nivel = (numeroDeMissoes >= 10) ? "Esse ninja está com mais de 10 missões" : "Esse ninja tem menos de 10 missões";
        System.out.println(nivel);



    }



}
