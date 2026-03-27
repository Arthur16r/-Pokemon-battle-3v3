package br.com.cefetmg.batalhapokemon.model.normal;

import br.com.cefetmg.batalhapokemon.model.Pokemon;

import br.com.cefetmg.batalhapokemon.model.dtos.Ataque;
import br.com.cefetmg.batalhapokemon.model.enums.Tipo;

public class Linoone extends Zigzagoon {
    public Linoone(String apelido) {
      super(apelido);
      this.especie = "Linoone";
      this.nivelEvolucao = 2;
      this.vidaMaxima = 225.0;
      this.vida = 225.0;
      this.ataque = 133.0;
      this.defesa = 119.0;
      this.ataque_especial = 103.0;
      this.defesa_especial=119.0;
      this.velocidade = 178.0;
      this.adicionarAtaque(new Ataque("Derrubada", 80, Tipo.NORMAL,0));
   }

   public Pokemon evoluir() {
      return new Obstagoon(this.getApelido());
   }

   public void realizarSom() {
      System.out.println("liiiinooone!");
   }

}
