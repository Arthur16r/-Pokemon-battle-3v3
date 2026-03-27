package br.com.cefetmg.batalhapokemon.model.planta;
import br.com.cefetmg.batalhapokemon.model.Pokemon;
import br.com.cefetmg.batalhapokemon.model.dtos.Ataque;
import br.com.cefetmg.batalhapokemon.model.enums.Tipo;

public class Treecko extends Pokemon {
    public Treecko(String apelido){
      super(apelido, "Treecko","Overgrow", Tipo.PLANTA, 1, 115.0, 65.0, 55.0, 85.0, 75.0, 90.0);
      this.adicionarAtaque(new Ataque("Drenagem gigante", 65, Tipo.PLANTA,1));
      this.adicionarAtaque(new Ataque("Arranhão", 45, Tipo.NORMAL,0));

    }
    public Pokemon evoluir() {
      return new Grovyle(this.getApelido());
   }

   public void realizarSom() {
      System.out.println("Treeckoo!");
   }
}
