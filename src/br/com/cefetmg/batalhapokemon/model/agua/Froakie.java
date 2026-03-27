package br.com.cefetmg.batalhapokemon.model.agua;
import br.com.cefetmg.batalhapokemon.model.Pokemon;
import br.com.cefetmg.batalhapokemon.model.dtos.Ataque;
import br.com.cefetmg.batalhapokemon.model.enums.Tipo;

 
public class Froakie extends Pokemon {
    public Froakie(String apelido){
      super(apelido, "Froakie","Torrent", Tipo.AGUA, 1, 116.0, 76.0, 60.0, 82.0, 64.0, 91.0);
      this.adicionarAtaque(new Ataque("pulso de Água", 60, Tipo.AGUA,1));
      this.adicionarAtaque(new Ataque("lambída", 40, Tipo.FANTASMA,1));
    } 
   

   public Pokemon evoluir() {
      return new Frogadier(this.getApelido());
   }

   public void realizarSom() {
      System.out.println("Froakie! Froakie!");
   }
}


