package br.com.cefetmg.batalhapokemon.model.planta;
import br.com.cefetmg.batalhapokemon.model.Pokemon;
import br.com.cefetmg.batalhapokemon.model.dtos.Ataque;
import br.com.cefetmg.batalhapokemon.model.enums.Tipo;

public class Sceptile  extends Grovyle{
    public Sceptile(String apelido){
      super(apelido);
      this.especie = "Rillaboom";
      this.nivelEvolucao = 3;
      this.vidaMaxima = 281.0;
      this.vida = 281.0;
      this.ataque = 206.0;
      this.defesa = 166.0;
      this.ataque_especial = 246.0;
      this.defesa_especial=206.0;
      this.velocidade = 276.0;
      this.adicionarAtaque(new Ataque("Pulso do Dragão", 90, Tipo.PLANTA,0));
    }
    public Pokemon evoluir() {
      return this;
   }

   public void realizarSom() {
      System.out.println("Sceptile!");
   }
}
