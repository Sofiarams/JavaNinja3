package Desafios;

public class UchihaD3 extends NinjaD3{

    String HabilidadeEspecial;

    public void MostrarHabilidadeEspecial(){
        System.out.println("Habilidade especial: " + HabilidadeEspecial);
    }

    @Override
    public void MostrarInformacoes() {
        super.MostrarInformacoes();
        MostrarHabilidadeEspecial();
    }
}
