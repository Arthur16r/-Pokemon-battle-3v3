package br.com.cefetmg.batalhapokemon.model.planta;
import br.com.cefetmg.batalhapokemon.model.Pokemon;
import br.com.cefetmg.batalhapokemon.model.dtos.Ataque;
import br.com.cefetmg.batalhapokemon.model.enums.Tipo;


public class Thwackey extends Grookey {
    public Thwackey(String apelido){
      super(apelido);
      this.especie = "Thwakey";
      this.nivelEvolucao = 2;
      this.vidaMaxima = 213.0;
      this.vida = 213.0;
      this.ataque = 155.0;
      this.defesa = 133.0;
      this.ataque_especial = 110.0;
      this.defesa_especial=118.0;
      this.velocidade = 148.0;
      this.adicionarAtaque(new Ataque("Deslizamento de grama", 75, Tipo.PLANTA,0));
    }
    public Pokemon evoluir() {
      return new Rillaboom(this.getApelido());
   }

   public void realizarSom() {
      System.out.println("Thhwakey!");
   }

}
