package NivelFacil;

import java.util.Scanner;

public class ScannerDoUsuario {

    public static void main(String[] args) {

        /*
        * Scanner = É um jeito de trazer o usuário para dentro da aplicação. (input)
        * Objetivo = O usuário vai criar um ninja e vamos validar os dados.
         */

        // ABRIR SCANNNER
        Scanner caixaDeTexto = new Scanner(System.in);  //Para capturar e processar a entrada do usuário SISTEMA ENTRAR/ABRIR)


        // Receber o nome do ninja
        System.out.println("Escreva aqui o nome do seu ninja: ");
        String nomeDoNinja = caixaDeTexto.nextLine(); // nextLine lê tudo que o usuário digitar (texto)
        System.out.println("O nome do seu ninja é " + nomeDoNinja);

        // Receber a idade do ninja
        System.out.println("Escreva aqui a idade do seu ninja ");
        int idadeDoNinja = caixaDeTexto.nextInt(); // nextInt lê tudo que o usuário digitar (Numero)
        System.out.println("A idade do seu ninja é " + idadeDoNinja + " anos");

        // Tratamento de dados
        if (idadeDoNinja >= 18) {
            System.out.println("Esse ninja é maior de idade e pode ir em missões fora da aldeia");
        } else {
            System.out.println("Esse ninja é muito novo ainda e não pode sair da aldeia ");
        }

        caixaDeTexto.close(); // Fechar o scanner/Sistema


    }


}
