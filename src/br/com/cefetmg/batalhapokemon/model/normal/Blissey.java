package br.com.cefetmg.batalhapokemon.model.normal;

import br.com.cefetmg.batalhapokemon.model.Pokemon;
import br.com.cefetmg.batalhapokemon.model.dtos.Ataque;
import br.com.cefetmg.batalhapokemon.model.enums.Tipo;

public class Blissey extends Chansey {

    public Blissey(String apelido) {
        super(apelido);

        this.especie = "Blissey";
        this.nivelEvolucao = 3;

        this.vidaMaxima = 651.0;
        this.vida = 651.0;
        this.ataque = 56.0;
        this.defesa = 56.0;
        this.ataque_especial = 186.0;
        this.defesa_especial = 306.0;
        this.velocidade = 146.0;

        this.adicionarAtaque(new Ataque("Derrubada",70, Tipo.NORMAL, 0));
    }

    public Pokemon evoluir() {
        return this; 
    }

    public void realizarSom() {
        System.out.println("Blisseyyyy!");
    }
}
