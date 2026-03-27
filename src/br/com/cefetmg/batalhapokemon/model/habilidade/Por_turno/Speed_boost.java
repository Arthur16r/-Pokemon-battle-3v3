package br.com.cefetmg.batalhapokemon.model.habilidade.Por_turno;
import br.com.cefetmg.batalhapokemon.model.enums.Status;
import br.com.cefetmg.batalhapokemon.model.habilidade.BuffpTurno;


public class Speed_boost extends BuffpTurno {
    public Speed_boost(){
        super(Status.VELOCIDADE, 1);
    }
}
