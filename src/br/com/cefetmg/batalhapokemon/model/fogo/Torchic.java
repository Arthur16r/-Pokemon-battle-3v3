package br.com.cefetmg.batalhapokemon.model.fogo;
import br.com.cefetmg.batalhapokemon.model.Pokemon;
import br.com.cefetmg.batalhapokemon.model.dtos.Ataque;
import br.com.cefetmg.batalhapokemon.model.enums.Tipo;


public class Torchic extends Pokemon {
    public Torchic(String apelido){
      super(apelido, "Torchic","Blaze", Tipo.FOGO, 1, 120.0, 65.0, 60.0,90.0, 70.0, 65.0);
      this.adicionarAtaque(new Ataque("Flame charge", 60, Tipo.FOGO,0));
      this.adicionarAtaque(new Ataque("Arranhão", 40, Tipo.NORMAL,0));
    }
    public Pokemon evoluir() {
      return new Cobuskem(this.getApelido());
   }

   public void realizarSom() {
      System.out.println("Torchic! Torchic!");
   }

}
