package br.com.cefetmg.batalhapokemon.model.agua;

import br.com.cefetmg.batalhapokemon.model.Pokemon;
import br.com.cefetmg.batalhapokemon.model.dtos.Ataque;
import br.com.cefetmg.batalhapokemon.model.enums.Tipo;

public class Frogadier extends Froakie {
    public Frogadier(String apelido) {
      super(apelido);
      this.especie = "Frogadier";
      this.nivelEvolucao = 2;
      this.vidaMaxima = 189.0;
      this.vida = 189.0;
      this.ataque = 122.0;
      this.defesa = 106.0;
      this.ataque_especial = 152.0;
      this.defesa_especial=112.0;
      this.velocidade = 173.0;
      this.adicionarAtaque(new Ataque("Dark Pulse", 80, Tipo.ESCURO,1));
   }

   public Pokemon evoluir() {
      return new Greninja(this.getApelido());
   }

   public void realizarSom() {
      System.out.println("Frogadierrrr!");
   }
}
