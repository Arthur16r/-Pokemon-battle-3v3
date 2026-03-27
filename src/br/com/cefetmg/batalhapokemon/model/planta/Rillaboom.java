package br.com.cefetmg.batalhapokemon.model.planta;
import br.com.cefetmg.batalhapokemon.model.Pokemon;
import br.com.cefetmg.batalhapokemon.model.dtos.Ataque;
import br.com.cefetmg.batalhapokemon.model.enums.Tipo;

public class Rillaboom extends Thwackey{
    public Rillaboom(String apelido){
      super(apelido);
      this.especie = "Rillaboom";
      this.nivelEvolucao = 3;
      this.vidaMaxima = 341.0;
      this.vida = 341.0;
      this.ataque = 286.0;
      this.defesa = 216.0;
      this.ataque_especial = 156.0;
      this.defesa_especial=176.0;
      this.velocidade = 206.0;
      this.adicionarAtaque(new Ataque("Martelo de Madeira", 100, Tipo.PLANTA,0));
    }
    public Pokemon evoluir() {
      return this;
   }

   public void realizarSom() {
      System.out.println("Rilla Rillaboooom!");
   }

}
