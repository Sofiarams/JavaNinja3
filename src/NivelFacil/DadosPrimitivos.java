package NivelFacil;

public class DadosPrimitivos {
    public static void main(String[] args) {
          /*
          * Dados primitivos - int, double, float, char, boolean, short.
          * Objetivo da aula: Criar um ninja - Naruro -
           **/
        int idade = 16;
        double altura  = 1.65;
        char inicial = 'N'; //usado para representar um único caractere
        boolean vivoOUmorto = true;
        Long SaldoBancario = 9999999L ; //Para valores maiores que 2147483647 pois valores maiores q esse o int não aceita.

        System.out.println(idade); //Comando para mostrar p User
        System.out.println(SaldoBancario);
        System.out.println(altura);
        System.out.println("O saldo bancário é = " + SaldoBancario);
        System.out.println("Minha idade é = " + idade);
    }


}