package br.com.cefetmg.batalhapokemon.model.planta;
import br.com.cefetmg.batalhapokemon.model.Pokemon;
import br.com.cefetmg.batalhapokemon.model.dtos.Ataque;
import br.com.cefetmg.batalhapokemon.model.enums.Tipo;


public class Grookey extends Pokemon {
    public Grookey(String apelido){
      super(apelido, "Grookey","Overgrow", Tipo.PLANTA, 1, 125.0, 85.0, 70.0, 60.0, 60.0, 85.0);
      this.adicionarAtaque(new Ataque("navalha de Folha", 65, Tipo.PLANTA,0));
      this.adicionarAtaque(new Ataque("Tapa", 45, Tipo.NORMAL,0));
    }

    public Pokemon evoluir() {
      return new Thwackey(this.getApelido());
   }

   public void realizarSom() {
      System.out.println("grokey! Grokey!");
   }
}
