package br.com.cefetmg.batalhapokemon.model.eletrico;
import br.com.cefetmg.batalhapokemon.model.Pokemon;
import br.com.cefetmg.batalhapokemon.model.dtos.Ataque;
import br.com.cefetmg.batalhapokemon.model.enums.Tipo;


public class Grubbin extends Pokemon {
    public Grubbin(String apelido){
    super(apelido, "Grubbin","Swarm", Tipo.ELETRICO, 1, 122.0, 82.0, 65.0, 75.0, 65.0, 66.0);
      this.adicionarAtaque(new Ataque("Fagulha", 60, Tipo.ELETRICO,0));
      this.adicionarAtaque(new Ataque("Mordida de inseto", 40, Tipo.INSETO,0));
    }
    public Pokemon evoluir() {
      return new Charjabug(this.getApelido());
   }

   public void realizarSom() {
      System.out.println("Grubben! Grub!");
   }
}

