package br.com.cefetmg.batalhapokemon.model.eletrico;

import br.com.cefetmg.batalhapokemon.model.Pokemon;
import br.com.cefetmg.batalhapokemon.model.dtos.Ataque;
import br.com.cefetmg.batalhapokemon.model.enums.Tipo;
import br.com.cefetmg.batalhapokemon.model.habilidade.imunidades.ParaRaios;

public class Pichu extends Pokemon {

    public Pichu(String apelido) {
        super(apelido, "Pichu", "Para raios", Tipo.ELETRICO,
                1,
                95.0,   
                60.0,   
                35.0,   
                55.0,   
                55.0,   
                80.0);  

        this.adicionarAtaque(new Ataque("Choquinho", 60, Tipo.ELETRICO, 1));
        this.adicionarAtaque(new Ataque("Cauda de ferro", 40, Tipo.METAL, 0));
        this.adicionarHabilidade(new ParaRaios());
    }
    

    public Pokemon evoluir() {
        return new Pikachu(this.getApelido());
    }

    public void realizarSom() {
        System.out.println("Pichuuuu!");
    }
}
