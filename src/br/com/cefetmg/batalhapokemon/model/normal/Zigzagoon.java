package br.com.cefetmg.batalhapokemon.model.normal;
import br.com.cefetmg.batalhapokemon.model.Pokemon;
import br.com.cefetmg.batalhapokemon.model.dtos.Ataque;
import br.com.cefetmg.batalhapokemon.model.enums.Tipo;

public class Zigzagoon extends Pokemon {
    public Zigzagoon(String apelido){
      super(apelido, "Zigagoon-galar","Pickup", Tipo.NORMAL, 1, 113.0, 50.0, 61.0, 50.0, 61.0, 80.0);
      this.adicionarAtaque(new Ataque("Cabeçada", 65, Tipo.NORMAL,0));
      this.adicionarAtaque(new Ataque("lambída", 40, Tipo.FANTASMA,1));
    }
   

   public Pokemon evoluir() {
      return new Linoone(this.getApelido());
   }

   public void realizarSom() {
      System.out.println("Ziiigggg! Zzagoon!");
   }
    

}
