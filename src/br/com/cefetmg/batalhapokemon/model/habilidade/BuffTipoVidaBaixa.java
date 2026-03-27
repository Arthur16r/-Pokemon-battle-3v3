package br.com.cefetmg.batalhapokemon.model.habilidade;

import br.com.cefetmg.batalhapokemon.model.*;
import br.com.cefetmg.batalhapokemon.model.dtos.Ataque;
import br.com.cefetmg.batalhapokemon.model.enums.Tipo;

public class BuffTipoVidaBaixa implements Habilidades {

    private final Tipo tipoBuffado;
    private final double multiplicador;

    public BuffTipoVidaBaixa(Tipo tipoBuffado, double multiplicador) {
        this.tipoBuffado = tipoBuffado;
        this.multiplicador = multiplicador;
    }

    @Override
    public double modificarDanoCausado(Pokemon atacante,Pokemon defensor, Ataque golpe, double dano) {
        if (defensor.getVida() <= defensor.getVidaMaxima() * 0.33 &&
            golpe.tipo() == tipoBuffado) {
            return dano * multiplicador;
        }
        return dano;
    }
}