package NivelIntermediario;

public class Main {
    static void main() {

        //Objeto 1
        cacadores Leorio = new cacadores();
        Leorio.nome = "Leorio Paradinight";
        Leorio.idade = 19;
        Leorio.objetivo = "Entrar na faculdade de Medicina";
        Leorio.AventuraAtivada();
        Leorio.AuraAtivada();

        //Criar o Killua - Killua é um OBJETO
        Zoldyck Killua = new Zoldyck();
        Killua.nome = "Killua Zoldyck";
        Killua.idade = 12;
        Killua.objetivo = "Ser melhor amigo do Gon";
        Killua.AtivarPoder();

        //Criar o Gon - gon é um OBJETO
        HxH Gon = new HxH();
        Gon.nome = "Gon Freecs";
        Gon.idade = 12;
        Gon.objetivo = "Encontrar o Ging";
        Gon.AuraAtivada();

        //Criar o Kurapika - Kurapica é um OBJETO
        HxH Kurapika = new HxH();
        Kurapika.nome = "Kurapika";
        Kurapika.idade = 17;
        Kurapika.objetivo = "Matar a Troupe Fantasma";
        Kurapika.AuraAtivada();

        //Criar o Vilao
        vilao Meruem = new vilao();
        Meruem.nome = "Meruem";
        Meruem.idade = 40;
        Meruem.objetivo = "Viver com a Komugi";
        Meruem.ReiDasFormigas();

        //Aplicando metodos aos meus objetos
        Killua.AuraAtivada();
        String chamandoMetodo = Killua.EuSouUmCacador();
        System.out.println(chamandoMetodo);
        int tempofaltante = Killua.anosParaFazerAProva(10);
        System.out.println("Sua idade é "+ Killua.idade + " então falta no mínimo " + tempofaltante + " anos para você prestar a prova" );

    }



}
