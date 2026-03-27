package br.com.cefetmg.batalhapokemon.model.eletrico;

import br.com.cefetmg.batalhapokemon.model.Pokemon;
import br.com.cefetmg.batalhapokemon.model.dtos.Ataque;
import br.com.cefetmg.batalhapokemon.model.enums.Tipo;

public class Raichu extends Pikachu {

    public Raichu(String apelido) {
        super(apelido);

        this.especie = "Raichu";
        this.nivelEvolucao = 3;

        this.vidaMaxima = 261.0;
        this.vida = 261.0;
        this.ataque = 216.0;
        this.defesa = 146.0;
        this.ataque_especial = 216.0;
        this.defesa_especial = 196.0;
        this.velocidade = 256.0;

        this.adicionarAtaque(new Ataque("Raio", 90, Tipo.ELETRICO, 1));
    }

    public Pokemon evoluir() {
        return this;
    }

    public void realizarSom() {
        System.out.println("Raiiiichu!");
    }
}
