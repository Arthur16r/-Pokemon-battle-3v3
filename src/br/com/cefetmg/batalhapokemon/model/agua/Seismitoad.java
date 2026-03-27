package br.com.cefetmg.batalhapokemon.model.agua;
import br.com.cefetmg.batalhapokemon.model.Pokemon;
import br.com.cefetmg.batalhapokemon.model.dtos.Ataque;
import br.com.cefetmg.batalhapokemon.model.enums.Tipo;

public class Seismitoad extends Palpitoad {
    public Seismitoad(String apelido){
      super(apelido);
      this.especie = "Seismitoad";
      this.nivelEvolucao = 3;
      this.vidaMaxima = 351.0;
      this.vida = 351.0;
      this.ataque = 226.0;
      this.defesa = 186.0;
      this.ataque_especial = 206.0;
      this.defesa_especial = 186.0;
      this.velocidade = 184.0;
      this.adicionarAtaque(new Ataque("Terremoto", 90, Tipo.TERRA,0));
    }
    public Pokemon evoluir() {
      return this;
   }

   public void realizarSom() {
      System.out.println("Seismitoadd!");
   }

}
