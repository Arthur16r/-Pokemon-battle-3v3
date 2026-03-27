package br.com.cefetmg.batalhapokemon.model.habilidade;
import br.com.cefetmg.batalhapokemon.model.Pokemon;

import br.com.cefetmg.batalhapokemon.model.enums.Status;

public class ReceberDano implements Habilidades {
    private final Status statusPalterar;
    private final int estagio;
    public ReceberDano(Status status,int estagio){
        this.statusPalterar = status;
        this.estagio = estagio;
    }

    //tenho que generalizar isso , poi por enquanto so serve para o flame body 
    @Override
    public void aoReceberDano(Pokemon defensor, Pokemon atacante) {
        if (Math.random() < 0.3) {
            atacante.alterarEstagio(statusPalterar, estagio);;
            System.out.println(atacante.getApelido() + statusPalterar+ " foi alterado por"+ estagio);
        }
    }
}
