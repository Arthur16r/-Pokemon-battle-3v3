package br.com.cefetmg.batalhapokemon.model.fogo;
import br.com.cefetmg.batalhapokemon.model.Pokemon;
import br.com.cefetmg.batalhapokemon.model.dtos.Ataque;
import br.com.cefetmg.batalhapokemon.model.enums.Tipo;

public class Talonflame extends Fletchinder {
    public Talonflame(String apelido){
      super(apelido);
      this.especie = "Talonflame";
      this.nivelEvolucao = 3;
      this.vidaMaxima = 297.0;
      this.vida =198.0;
      this.ataque = 178.0;
      this.defesa = 184.0;
      this.ataque_especial = 184.0;
      this.defesa_especial = 174.0;
      this.velocidade = 288.0;
      this.adicionarAtaque(new Ataque("Blitz de Fogo", 100, Tipo.FOGO,0));
    }
    public Pokemon evoluir() {
      return this;
   }

   public void realizarSom() {
      System.out.println("Talonnnflame!");
   }

}
