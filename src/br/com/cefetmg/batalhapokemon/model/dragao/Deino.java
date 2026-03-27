package br.com.cefetmg.batalhapokemon.model.dragao;
import br.com.cefetmg.batalhapokemon.model.Pokemon;
import br.com.cefetmg.batalhapokemon.model.dtos.Ataque;
import br.com.cefetmg.batalhapokemon.model.enums.Tipo;


    
    
public class Deino extends Pokemon{
    public Deino(String apelido){
      super(apelido, "Deino","Hustle", Tipo.DRAGAO, 1, 127.0, 85.0, 70.0, 65.0, 70.0, 58.0);
      this.adicionarAtaque(new Ataque("Sopro Do Dragão", 60, Tipo.DRAGAO,1));
      this.adicionarAtaque(new Ataque("Cabeçada", 45, Tipo.NORMAL,0));
   }

   public Pokemon evoluir() {
      return new Zweilous(this.getApelido());
   }

   public void realizarSom() {
      System.out.println("Deino ! Deiiiinooo!");
   }
}
