package br.com.cefetmg.batalhapokemon.model.habilidade;

import br.com.cefetmg.batalhapokemon.model.*;
import br.com.cefetmg.batalhapokemon.model.dtos.Ataque;
import br.com.cefetmg.batalhapokemon.model.enums.Tipo;

public class ImunidadeTipo implements Habilidades {

    private final Tipo tipoImune;

    public ImunidadeTipo(Tipo tipoImune) {
        this.tipoImune = tipoImune;
    }

    @Override
    public double modificarDanoRecebido(Pokemon usuario, Pokemon atacante,
                                         Ataque golpe, double dano) {
        if (golpe.tipo() == tipoImune) {
            System.out.println(usuario.getApelido() +
                " é imune a ataques do tipo " + tipoImune + "!");
            return 0.0;
        }
        return dano;
    }
}