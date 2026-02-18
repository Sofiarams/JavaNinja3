package NivelFacil;

import java.util.Scanner;

public class EstudoSwitchCases {
    public static void main(String[] args) {

        /*
        * SwitchCases: Que serve para gerar casos específicos.
        * Objetivos: Prdir para o usuário escolher entre os ninjas.
         */

        // Mostarr opções / Abrir caixa
        Scanner scanner = new Scanner(System.in);

        System.out.println("Escolhe um personagem: ");
        System.out.println("1 - Luffy");
        System.out.println("2 - Zoro");
        System.out.println("3 - Sanji");

        // Pedir para o usuário escolher uma opção
        int escolhaDoUsuario = scanner.nextInt();

        System.out.println("Você escolheu o número: " + escolhaDoUsuario);

        // Mensagem ao escolher
        switch (escolhaDoUsuario) {
            case 1:
                System.out.println("O usuário escolheu o Luffy");
                break;

            case 2:
                System.out.println("O usuário escolheu o Zoro");
                break;

            case 3:
                System.out.println("O usuário escolheu o Sanji");
                break;

            default:
                System.out.println("Você digitou uma resposta inválida, tente denovo!");
        }

        // Fechar caixa
        scanner.close();
    }

}
