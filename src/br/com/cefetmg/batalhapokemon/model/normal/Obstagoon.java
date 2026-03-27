package br.com.cefetmg.batalhapokemon.model.normal;

import br.com.cefetmg.batalhapokemon.model.Pokemon;
import br.com.cefetmg.batalhapokemon.model.dtos.Ataque;
import br.com.cefetmg.batalhapokemon.model.enums.Tipo;

public class Obstagoon extends Linoone {
    public Obstagoon(String apelido) {
      super(apelido);
      this.especie = "Obstagoon-galar";
      this.habilidade = "Guts";
      this.nivelEvolucao = 3;
      this.vidaMaxima = 327.0;
      this.vida =327.0;
      this.ataque = 216.0;
      this.defesa = 238.0;
      this.ataque_especial = 156.0;
      this.defesa_especial = 198.0;
      this.velocidade = 226.0;
      this.adicionarAtaque(new Ataque("Triturar", 85, Tipo.ESCURO,0));
   }

   public Pokemon evoluir() {
      return this;
   }

   public void realizarSom() {
      System.out.println("Obstagon! Obstagoon");
   }

}
