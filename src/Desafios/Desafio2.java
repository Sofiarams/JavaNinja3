package Desafios;

import java.lang.classfile.instruction.SwitchCase;
import java.util.Scanner;

public class Desafio2 {
    public static void main(String[] args) {

        int menu = 0;
        int piratasCadastros = 0;
        String[] nomesPiratas = new String[6];

        Scanner cadastro = new Scanner(System.in);

        while (menu != 3) {

            System.out.println("===== Menu Pirata =====");
            System.out.println("1. Cadastro Pirata");
            System.out.println("2. Listar piratas cadastrados");
            System.out.println("3. Sair");
            System.out.print("Escolha uma opção: ");

            menu = cadastro.nextInt();
            cadastro.nextLine();

            switch (menu) {
                case 1:
                    if (piratasCadastros < 6) {
                        System.out.println("Cadastro de pirata");

                        System.out.print("Qual o seu nome: ");
                        nomesPiratas[piratasCadastros] = cadastro.nextLine();
                        System.out.println("Pirata cadastrado com sucesso!");
                        piratasCadastros++;
                    } else {
                        System.out.println("Limite de piratas atingido!");
                    }
                    break;

                    case 2:
                        if (piratasCadastros == 0) {
                            System.out.println("Nenhum pirata cadastrado.");
                        } else {
                            for (int i = 0; i < piratasCadastros; i++) {
                                    System.out.println((i + 1) + " - " + nomesPiratas[i]);
                            }
                        }
                        break;
                        case 3:
                            System.out.println("Saindo...");
                        break;
                        default: System.out.println("Opção inválida!");
            }
        }

        cadastro.close();
    }
}
