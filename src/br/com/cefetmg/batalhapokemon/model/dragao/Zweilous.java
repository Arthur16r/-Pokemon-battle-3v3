package br.com.cefetmg.batalhapokemon.model.dragao;
import br.com.cefetmg.batalhapokemon.model.Pokemon;
import br.com.cefetmg.batalhapokemon.model.dtos.Ataque;
import br.com.cefetmg.batalhapokemon.model.enums.Tipo;


public class Zweilous extends Deino {
    public Zweilous(String apelido){
      super (apelido);
      this.especie = "Zweilous";
      this.nivelEvolucao = 2;
      this.vidaMaxima = 216.0;
      this.vida = 216.0;
      this.ataque = 155.0;
      this.defesa = 133.0;
      this.ataque_especial = 125.0;
      this.defesa_especial=133.0;
      this.velocidade = 115.0;
      this.adicionarAtaque(new Ataque("Pulso Da escuridão", 90, Tipo.ESCURO,1));}

        public Pokemon evoluir() {
            return new Hydreigon(this.getApelido());
        }

        public void realizarSom() {
            System.out.println("Zweilous!");
        }
}