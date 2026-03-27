package br.com.cefetmg.batalhapokemon.model.eletrico;
import br.com.cefetmg.batalhapokemon.model.Pokemon;
import br.com.cefetmg.batalhapokemon.model.dtos.Ataque;
import br.com.cefetmg.batalhapokemon.model.enums.Tipo;

public class Vikavolt extends Charjabug {
    public Vikavolt(String apelido){
      super(apelido);
      this.especie = "Vikavolt";
      this.nivelEvolucao = 3;
      this.vidaMaxima = 395.0;
      this.vida = 395.0;
      this.ataque = 176.0;
      this.defesa = 216.0;
      this.ataque_especial = 326.0;
      this.defesa_especial = 186.0;
      this.velocidade = 122.0;
      this.adicionarAtaque(new Ataque("Choque do trovão", 90, Tipo.ELETRICO,1));
    }
    public Pokemon evoluir() {
      return this;
   }

   public void realizarSom() {
      System.out.println("Vikavolt!");
   }

}
