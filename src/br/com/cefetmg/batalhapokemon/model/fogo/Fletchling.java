package br.com.cefetmg.batalhapokemon.model.fogo;
import br.com.cefetmg.batalhapokemon.model.Pokemon;
import br.com.cefetmg.batalhapokemon.model.dtos.Ataque;
import br.com.cefetmg.batalhapokemon.model.enums.Tipo;

public class Fletchling extends Pokemon {
    public Fletchling(String apelido){
        super(apelido,"fletchling","flame body",Tipo.FOGO,1,120,70,63,60,58,82);
        this.adicionarAtaque(new Ataque("Flame charge", 60, Tipo.FOGO,0));
        this.adicionarAtaque(new Ataque("Bicada", 55, Tipo.VOADOR,0));
    }
    public Pokemon evoluir() {
      return new Fletchinder(this.getApelido());
   }

   public void realizarSom() {
      System.out.println("fletchling! fletch!");
   }

}
