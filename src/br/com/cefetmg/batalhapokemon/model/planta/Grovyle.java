package br.com.cefetmg.batalhapokemon.model.planta;
import br.com.cefetmg.batalhapokemon.model.Pokemon;
import br.com.cefetmg.batalhapokemon.model.dtos.Ataque;
import br.com.cefetmg.batalhapokemon.model.enums.Tipo;

public class Grovyle extends Treecko{
    public Grovyle(String apelido){
      super(apelido);
      this.especie = "Grovyle";
      this.nivelEvolucao = 2;
      this.vidaMaxima = 183.0;
      this.vida = 183.0;
      this.ataque = 125.0;
      this.defesa = 95.0;
      this.ataque_especial = 155.0;
      this.defesa_especial=125.0;
      this.velocidade = 170.0;
      this.adicionarAtaque(new Ataque("Tempestade de folha", 80, Tipo.PLANTA,1));
    }
    public Pokemon evoluir() {
      return new Sceptile(this.getApelido());
   }

   public void realizarSom() {
      System.out.println("Grovyle!");
   }
    

}
