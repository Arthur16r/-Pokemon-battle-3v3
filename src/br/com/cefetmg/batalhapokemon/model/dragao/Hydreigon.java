package br.com.cefetmg.batalhapokemon.model.dragao;
import br.com.cefetmg.batalhapokemon.model.Pokemon;
import br.com.cefetmg.batalhapokemon.model.dtos.Ataque;
import br.com.cefetmg.batalhapokemon.model.enums.Tipo;


public class Hydreigon extends Zweilous {
    public Hydreigon(String apelido) {
      super(apelido);
      this.especie = "Hydreigon";
      this.habilidade = "Levitate";
      this.nivelEvolucao = 3;
      this.vidaMaxima = 325.0;
      this.vida = 325.0;
      this.ataque = 246.0;
      this.defesa = 216.0;
      this.ataque_especial = 286.0;
      this.defesa_especial = 216.0;
      this.velocidade = 232.0;
      this.adicionarAtaque(new Ataque("Pulso do Dragão", 90, Tipo.DRAGAO,1));
   }
   public Pokemon evoluir() {
      return this;
   }

   public void realizarSom() {
      System.out.println("hydreigon!");
   }
  }