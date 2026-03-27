package br.com.cefetmg.batalhapokemon.model.normal;

import br.com.cefetmg.batalhapokemon.model.Pokemon;
import br.com.cefetmg.batalhapokemon.model.dtos.Ataque;
import br.com.cefetmg.batalhapokemon.model.enums.Tipo;

public class Happiny extends Pokemon {

    public Happiny(String apelido) {
        super(apelido, "Happiny", "Natural Cure", Tipo.NORMAL,
                1,
                175.0,  
                25.0,   
                25.0,   
                35.0,   
                85.0,  
                50.0);  

        this.adicionarAtaque(new Ataque("Tapa", 45, Tipo.NORMAL, 0));
        this.adicionarAtaque(new Ataque("Desarmando Voz", 20, Tipo.FADA, 0));
    }

    public Pokemon evoluir() {
        return new Chansey(this.getApelido());
    }

    public void realizarSom() {
        System.out.println("Happinyyyy!");
    }
}
