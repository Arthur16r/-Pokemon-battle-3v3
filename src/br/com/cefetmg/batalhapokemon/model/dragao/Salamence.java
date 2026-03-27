package br.com.cefetmg.batalhapokemon.model.dragao;


import br.com.cefetmg.batalhapokemon.model.Pokemon;
import br.com.cefetmg.batalhapokemon.model.dtos.Ataque;
import br.com.cefetmg.batalhapokemon.model.enums.Tipo;

public class Salamence extends Shelgon {
    public Salamence(String apelido) {
      super(apelido);
      this.especie = "Salamence";
      this.habilidade = "Intimidate";
      this.nivelEvolucao = 3;
      this.vidaMaxima = 331.0;
      this.vida = 331.0;
      this.ataque = 306.0;
      this.defesa = 196.0;
      this.ataque_especial = 256.0;
      this.defesa_especial = 196.0;
      this.velocidade = 236.0;
      this.adicionarAtaque(new Ataque("Lamina Dupla", 90, Tipo.VOADOR,0));
   }

   public Pokemon evoluir() {
      return this;
   }

   public void realizarSom() {
      System.out.println("Sala Salamence!");
   }
}
