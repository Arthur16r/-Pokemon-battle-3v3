package br.com.cefetmg.batalhapokemon.model.habilidade;
import br.com.cefetmg.batalhapokemon.model.Pokemon;
import br.com.cefetmg.batalhapokemon.model.enums.Status;




public class BuffpTurno implements Habilidades{
    private final Status status_alt;
    private final int estagio;

    public BuffpTurno(Status status,int estagio){
        this.estagio=estagio;
        this.status_alt=status;

    }
    @Override
    public void aoFimDoTurno(Pokemon usuario) {
        
        usuario.alterarEstagio(status_alt, estagio);
        System.out.println("O" + status_alt+ " foi alterado por"+estagio);
    }
}
