package NivelFacil;

public class Array {
    public static void main(String[] args) {


        // Stringg inicializam com Null
   String[] Frutas = new String[5]; //Serve como espaços para alocar na memória e definimos nessa string o espaço disponível
        Frutas[0] = "Goiaba";
        Frutas[1] = "Morango";
        Frutas[2] = "Uva";
        Frutas[3] = "Banana";
        System.out.println(Frutas[4]);

        //Int inicializam com 0
        int[] idade = new int[4];
        System.out.println(idade[3]);

        //Boolean inicializam com FALSE
        boolean[] verdadeiroOUfalso = new boolean[4];
        System.out.println(verdadeiroOUfalso[3]);

        //Double inicializam com 0.0
        double[] flutuante = new double[4];
        System.out.println(flutuante[3]);

        //redeclarar array

        Frutas = new String[5];
        Frutas[0] = "Pêra";
        Frutas[1] = "Abacaxi";
        Frutas[2] = "Manga";
        Frutas[3] = "Caqui";
        Frutas[4] = "Maracuja";
        //System.out.println(Frutas[0]);

        for (int i = 0; i <5; i++) {
            System.out.println(Frutas[i]);

        }




    }

}
