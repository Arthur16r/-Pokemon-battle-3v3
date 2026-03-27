package br.com.cefetmg.batalhapokemon.model.agua;

import br.com.cefetmg.batalhapokemon.model.Pokemon;
import br.com.cefetmg.batalhapokemon.model.dtos.Ataque;
import br.com.cefetmg.batalhapokemon.model.enums.Tipo;

public class Greninja extends Frogadier{
    public Greninja(String apelido) {
      super(apelido);
      this.especie = "Greninja";
      this.nivelEvolucao = 3;
      this.vidaMaxima = 285.0;
      this.vida = 285.0;
      this.ataque = 226.0;
      this.defesa = 170.0;
      this.ataque_especial = 242.0;
      this.defesa_especial = 178.0;
      this.velocidade = 280.0;
      this.adicionarAtaque(new Ataque("Shuriken De Água", 85, Tipo.AGUA,1));
   }

   public Pokemon evoluir() {
      return this;
   }

   public void realizarSom() {
      System.out.println("Greninjaaa!");
   }
}
