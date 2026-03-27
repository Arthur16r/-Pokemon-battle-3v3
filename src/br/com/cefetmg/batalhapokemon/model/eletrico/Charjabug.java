package br.com.cefetmg.batalhapokemon.model.eletrico;
import br.com.cefetmg.batalhapokemon.model.Pokemon;
import br.com.cefetmg.batalhapokemon.model.dtos.Ataque;
import br.com.cefetmg.batalhapokemon.model.enums.Tipo;

public class Charjabug extends Grubbin {
    public Charjabug(String apelido){
      super(apelido);
      this.especie = "Charjabug";
      this.nivelEvolucao = 2;
      this.vidaMaxima = 193.0;
      this.vida = 193.0;
      this.ataque = 151.0;
      this.defesa = 170.0;
      this.ataque_especial = 110.0;
      this.defesa_especial=140.0;
      this.velocidade = 82.0;
      this.adicionarAtaque(new Ataque("Troca de voltagem", 70, Tipo.ELETRICO,1));
    }

    public Pokemon evoluir() {
      return new Vikavolt(this.getApelido());
   }

   public void realizarSom() {
      System.out.println("Chaaaarrrjabug!");
   }
}
