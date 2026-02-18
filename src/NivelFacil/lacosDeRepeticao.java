package NivelFacil;

public class lacosDeRepeticao {
    public static void main(String[] args) {

        /*
         * Laços de repetição: Vão reepetir infinitamente ou até atingir o parâmetro desejado.
         * While = For
         */

        // WHILE (condição) Enquanto for verdadeira {tudo aqui vai acontecer} Menus, validação

        int numeroDeCarnes = 0;
        int numeroMaxDeCarnes = 39;

        /*while (numeroDeCarnes <= numeroMaxDeCarnes) {
            numeroDeCarnes++;

            String frase = (numeroDeCarnes == 1)
            ? "Luffy comeu " + numeroDeCarnes + " pedaço de carne!"
            : "Luffy comeu " + numeroDeCarnes + " pedaços de carne!";
            System.out.println(frase);
            } */

        // FOR Contadores, listas

        for (int i = 1; i <= numeroMaxDeCarnes; i++) {
            String frase = (i == 1)
                    ? "Luffy comeu " + i + " pedaço de carne!"
                    : "Luffy comeu " + i + " pedaços de carne!";
            System.out.println(frase);
        }
    }
}
