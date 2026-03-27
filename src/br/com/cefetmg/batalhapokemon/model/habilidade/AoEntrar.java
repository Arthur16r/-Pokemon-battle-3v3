package br.com.cefetmg.batalhapokemon.model.habilidade;
import br.com.cefetmg.batalhapokemon.model.Pokemon;
import br.com.cefetmg.batalhapokemon.model.enums.Status;


public class AoEntrar implements Habilidades {
    private final int estagio;
    private final Status statusAlterado;
    public AoEntrar(int multiply,Status status_alt){
        this.estagio=multiply;
        this.statusAlterado=status_alt;

    }
   
    @Override
    public void aoEntrarEmBatalha(Pokemon usuario, Pokemon oponente) {
        oponente.alterarEstagio( statusAlterado, estagio);
        System.out.println("O" + statusAlterado +" de " + oponente.getApelido() + " foi alterado!");
    }

}
