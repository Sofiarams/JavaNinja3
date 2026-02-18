package Desafios;

import java.util.Scanner;

public class Desafio3 {
    public static void main(String[] args) {

        int Menu = 0;
        int CadastroNinja = 0;
        UchihaD3 NovoNinja= null;


        //Ninja 1
        UchihaD3 Naruto = new UchihaD3();
        Naruto.nome = "Naruto Uzumaki";
        Naruto.idade = 15;
        Naruto.missao = "Escovar as árvores da vila da folha";
        Naruto.NivelDeDificuldade = "Baixo";
        Naruto.StatusMissao = "Procrastinou e não concluiu!";
        Naruto.HabilidadeEspecial = "Dançar sob a chuva";


        //Ninja 2
        UchihaD3 Sasuke = new UchihaD3();
        Sasuke.nome = "Sasuke Uchiha";
        Sasuke.idade = 15;
        Sasuke.missao = "Ignorar todo mundo e fingir que é misterioso";
        Sasuke.NivelDeDificuldade = "Extremamente dramático";
        Sasuke.StatusMissao = "Concluída com sucesso (ninguém falou com ele)";
        Sasuke.HabilidadeEspecial = "Ser mestre no League of Legends";


        //Ninja 3
        UchihaD3 Sakura = new UchihaD3();
        Sakura.nome = "Sakura Haruno";
        Sakura.idade = 15;
        Sakura.missao = "Dar sermão no Naruto e correr atrás do Sasuke";
        Sakura.NivelDeDificuldade = "Emocionalmente instável";
        Sakura.StatusMissao = "Parcialmente concluída (Naruto levou um soco)";
        Sakura.HabilidadeEspecial = "Declarações romanticas com as musicas do Roberto Carlos";

        Scanner Cadastros = new Scanner(System.in);

        while (Menu != 3) {
            System.out.println("Menu");
            System.out.println("1. Exibir informações de ninjas cadastrados");
            System.out.println("2. Adicionar novo ninja ");
            System.out.println("3. Sair");
            System.out.println("Escolha uma opção");

            Menu = Cadastros.nextInt();
            Cadastros.nextLine();

            switch (Menu) {
                case 1:
                    System.out.println("Ninjas Cadastrados");
                    Naruto.MostrarInformacoes();
                    System.out.println("__________________________________");
                    Sasuke.MostrarInformacoes();
                    System.out.println("__________________________________");
                    Sakura.MostrarInformacoes();
                    System.out.println("__________________________________");

                    if (NovoNinja != null) {
                        NovoNinja.MostrarInformacoes();
                    }

                    break;

                case 2:
                    if (CadastroNinja < 1) {
                        NovoNinja = new UchihaD3();

                        System.out.println("Cadastro Ninja");

                        System.out.println("Qual o seu nome: ");
                        NovoNinja.nome  = Cadastros.nextLine();
                        System.out.println("__________________________________");

                        System.out.println("Qual a sua idade: ");
                        NovoNinja.idade = Cadastros.nextInt();
                        Cadastros.nextLine();
                        System.out.println("__________________________________");

                        System.out.println("Qual a sua Missão: ");
                        NovoNinja.missao = Cadastros.nextLine();
                        System.out.println("__________________________________");

                        System.out.println("Nível de dificuldade da missão: ");
                        NovoNinja.NivelDeDificuldade = Cadastros.nextLine();
                        System.out.println("__________________________________");

                        System.out.println("Status da missão: ");
                        NovoNinja.StatusMissao = Cadastros.nextLine();
                        System.out.println("__________________________________");

                        System.out.println("Qual a sua Habilidade especial: ");
                        NovoNinja.HabilidadeEspecial = Cadastros.nextLine();
                        System.out.println("__________________________________");

                        System.out.println("Ninja cadastrado com sucesso!");
                        CadastroNinja++;
                    } else {
                        System.out.println("Limite de cadastros atingidos :c");
                    }
                    break;

                case 3:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção inválida!");

            }
        }
            Cadastros.close();
        }
    }