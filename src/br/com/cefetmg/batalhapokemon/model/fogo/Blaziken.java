package br.com.cefetmg.batalhapokemon.model.fogo;
import br.com.cefetmg.batalhapokemon.model.Pokemon;
import br.com.cefetmg.batalhapokemon.model.dtos.Ataque;
import br.com.cefetmg.batalhapokemon.model.enums.Tipo;


public class Blaziken extends Cobuskem {
    public Blaziken(String apelido) {
      super(apelido);
      this.especie = "Blaziken";
      this.habilidade = "Speed Boost";
      this.nivelEvolucao = 3;
      this.vidaMaxima = 301.0;
      this.vida =301.0;
      this.ataque = 276.0;
      this.defesa = 176.0;
      this.ataque_especial = 256.0;
      this.defesa_especial = 176.0;
      this.velocidade = 196.0;
      this.adicionarAtaque(new Ataque("blitz de Fogo", 100, Tipo.FOGO,0));
   }

   public Pokemon evoluir() {
      return this;
   }

   public void realizarSom() {
      System.out.println("Blazikennnnn!");
   }


}
