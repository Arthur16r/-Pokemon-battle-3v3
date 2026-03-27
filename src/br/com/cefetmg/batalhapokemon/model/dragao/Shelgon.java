package br.com.cefetmg.batalhapokemon.model.dragao;
import br.com.cefetmg.batalhapokemon.model.Pokemon;
import br.com.cefetmg.batalhapokemon.model.dtos.Ataque;
import br.com.cefetmg.batalhapokemon.model.enums.Tipo;

public class Shelgon extends Bagon{
    public Shelgon(String apelido) {
      super(apelido);
      this.especie = "Shelgon";
      this.nivelEvolucao = 2;
      this.vidaMaxima = 205.0;
      this.vida = 205.0;
      this.ataque = 145.0;
      this.defesa = 178.0;
      this.ataque_especial = 118.0;
      this.defesa_especial=103.0;
      this.velocidade = 103.0;
      this.adicionarAtaque(new Ataque("Outrage", 90, Tipo.DRAGAO,0));
   }

   public Pokemon evoluir() {
      return new Salamence(this.getApelido());
   }

   public void realizarSom() {
      System.out.println("Shelgon shell!");
   }

}






  