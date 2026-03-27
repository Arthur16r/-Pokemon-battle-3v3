package br.com.cefetmg.batalhapokemon.model.dragao;
import br.com.cefetmg.batalhapokemon.model.Pokemon;
import br.com.cefetmg.batalhapokemon.model.dtos.Ataque;
import br.com.cefetmg.batalhapokemon.model.enums.Tipo;

public class Bagon extends Pokemon {
    public Bagon(String apelido){
      super(apelido, "Bagon","Rock Head", Tipo.DRAGAO, 1, 120.0, 95.0, 80.0, 60.0, 50.0, 70.0);
      this.adicionarAtaque(new Ataque("Garra De Dragão", 60, Tipo.DRAGAO,0));
      this.adicionarAtaque(new Ataque("Mordida", 35, Tipo.NORMAL,0));
   }

   public Pokemon evoluir() {
      return new Shelgon(this.getApelido());
   }

   public void realizarSom() {
      System.out.println("Baagon! Baagon!");
   }
    }



 

