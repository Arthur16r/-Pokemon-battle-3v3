package br.com.cefetmg.batalhapokemon.model.fogo;
import br.com.cefetmg.batalhapokemon.model.Pokemon;
import br.com.cefetmg.batalhapokemon.model.dtos.Ataque;
import br.com.cefetmg.batalhapokemon.model.enums.Tipo;


public class Cobuskem extends Torchic{
    public Cobuskem(String apelido) {
      super(apelido);
      this.especie = "Combuskem";
      this.nivelEvolucao = 2;
      this.vidaMaxima = 198.0;
      this.vida = 198.0;
      this.ataque = 155.0;
      this.defesa = 118.0;
      this.ataque_especial = 115.0;
      this.defesa_especial=118.0;
      this.velocidade = 110.0;
      this.adicionarAtaque(new Ataque("Chute Duplo", 75, Tipo.LUTADOR,0));
   }

   public Pokemon evoluir() {
      return new Blaziken(this.getApelido());
   }

   public void realizarSom() {
      System.out.println("Combusken Co!");
   }

}
