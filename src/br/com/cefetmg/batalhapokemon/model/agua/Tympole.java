package br.com.cefetmg.batalhapokemon.model.agua;
import br.com.cefetmg.batalhapokemon.model.Pokemon;
import br.com.cefetmg.batalhapokemon.model.dtos.Ataque;
import br.com.cefetmg.batalhapokemon.model.enums.Tipo;

public class Tympole extends Pokemon {
    public Tympole(String apelido){
        super(apelido, "Tympole","Water absorv", Tipo.AGUA, 1, 125.0, 70.0, 60.0, 70.0, 60.0, 84.0);
      this.adicionarAtaque(new Ataque("Bolhas", 50, Tipo.AGUA,1));
      this.adicionarAtaque(new Ataque("Tiro de lama", 50, Tipo.TERRA,1));
    }
    public Pokemon evoluir() {
      return new Palpitoad(this.getApelido());
   }

   public void realizarSom() {
      System.out.println("tymm! tympole!");
   }

}
