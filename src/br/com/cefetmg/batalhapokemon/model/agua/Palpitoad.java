package br.com.cefetmg.batalhapokemon.model.agua;
import br.com.cefetmg.batalhapokemon.model.Pokemon;
import br.com.cefetmg.batalhapokemon.model.dtos.Ataque;
import br.com.cefetmg.batalhapokemon.model.enums.Tipo;

public class Palpitoad extends Tympole {
    public Palpitoad(String apelido){
      super(apelido);
      this.especie = "Palpitoad";
      this.nivelEvolucao = 2;
      this.vidaMaxima = 220.0;
      this.vida = 220.0;
      this.ataque = 125.0;
      this.defesa = 110.0;
      this.ataque_especial = 125.0;
      this.defesa_especial=110.0;
      this.velocidade = 131.0;
      this.adicionarAtaque(new Ataque("Escaldar", 70, Tipo.AGUA,1));
    }
    public Pokemon evoluir() {
      return new Seismitoad(this.getApelido());
   }

   public void realizarSom() {
      System.out.println("Politoad poli!");
   }

}
