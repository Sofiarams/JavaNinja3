package NivelFacil;

public class Array2D {
    static void main() {
        /* Um array que vai levar outros dentro ARRAY DE REFERÊNCIA, MATRIZ*/

        String[][] familiaEmembros = new String[4][4];

        familiaEmembros[0][0] = "Família Zoldyck";
        familiaEmembros[0][1] = "Killua";
        familiaEmembros[0][2] = "Vô Zeno";
        familiaEmembros[0][3] = "Alluka";

        familiaEmembros[1][0] = "Família Freecss";
        familiaEmembros[1][1] = "Gon";
        familiaEmembros[1][2] = "Ging Freecss ";
        familiaEmembros[1][3] = "Srta. Mito";

        familiaEmembros[2][0] = "Amigos";
        familiaEmembros[2][1] = "Kurapika";
        familiaEmembros[2][2] = "Gon";
        familiaEmembros[2][3] = "Killua";

        familiaEmembros[3][0] = "Inimigos";
        familiaEmembros[3][1] = "Illumi";
        familiaEmembros[3][2] = "Chrollo";
        familiaEmembros[3][3] = "Hisoka (porqueira)";

        for (int i = 0; i < familiaEmembros.length; i++) {
            for (int j = 0; j < familiaEmembros[i].length; j++)
            System.out.println(familiaEmembros[i][j]);

        }

    }

}
