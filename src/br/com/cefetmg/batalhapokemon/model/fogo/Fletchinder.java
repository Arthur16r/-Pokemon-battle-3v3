package br.com.cefetmg.batalhapokemon.model.fogo;
import br.com.cefetmg.batalhapokemon.model.Pokemon;
import br.com.cefetmg.batalhapokemon.model.dtos.Ataque;
import br.com.cefetmg.batalhapokemon.model.enums.Tipo;

public class Fletchinder extends Fletchling{
    public Fletchinder(String apelido){
      super(apelido);
      this.especie = "Fletchinder";
      this.nivelEvolucao = 2;
      this.vidaMaxima = 201.0;
      this.vida = 201.0;
      this.ataque = 137.0;
      this.defesa = 110.0;
      this.ataque_especial = 112.0;
      this.defesa_especial=106.0;
      this.velocidade = 154.0;
      this.adicionarAtaque(new Ataque("Pássaro Bravo", 75, Tipo.VOADOR,0));
    }
    public Pokemon evoluir() {
      return new Talonflame(this.getApelido());
   }

   public void realizarSom() {
      System.out.println("fletchinder! chinder!");
   }
}
