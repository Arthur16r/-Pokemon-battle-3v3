package br.com.cefetmg.batalhapokemon.model.eletrico;

import br.com.cefetmg.batalhapokemon.model.Pokemon;
import br.com.cefetmg.batalhapokemon.model.dtos.Ataque;
import br.com.cefetmg.batalhapokemon.model.enums.Tipo;

public class Pikachu extends Pichu {

    public Pikachu(String apelido) {
        super(apelido);

        this.especie = "Pikachu";
        this.nivelEvolucao = 2;

        this.vidaMaxima = 160.0;
        this.vida = 160.0;
        this.ataque = 110.0;
        this.defesa = 88.0;
        this.ataque_especial = 103.0;
        this.defesa_especial = 103.0;
        this.velocidade = 163.0;

        this.adicionarAtaque(new Ataque("Choque do Trovão", 75, Tipo.ELETRICO, 0));
    }

    public Pokemon evoluir() {
        return new Raichu(this.getApelido());
    }

    public void realizarSom() {
        System.out.println("Pikachuuuuu!");
    }
}
