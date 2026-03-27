package br.com.cefetmg.batalhapokemon.model.normal;
import br.com.cefetmg.batalhapokemon.model.Pokemon;
import br.com.cefetmg.batalhapokemon.model.dtos.Ataque;
import br.com.cefetmg.batalhapokemon.model.enums.Tipo;

public class Chansey extends Happiny {

    public Chansey(String apelido) {
        super(apelido);
        this.especie = "Chansey";
        this.nivelEvolucao = 2;
        this.vidaMaxima = 483.0;
        this.vida = 483.0;
        this.ataque = 35.0;
        this.defesa = 35.0;
        this.ataque_especial = 80.0;
        this.defesa_especial = 185.0;
        this.velocidade = 103.0;

        this.adicionarAtaque(new Ataque("Abalo sismico", 60, Tipo.LUTADOR, 1));
    }

    public Pokemon evoluir() {
        return new Blissey(this.getApelido());
    }

    public void realizarSom() {
        System.out.println("Chanseeeeey!");
    }
}
