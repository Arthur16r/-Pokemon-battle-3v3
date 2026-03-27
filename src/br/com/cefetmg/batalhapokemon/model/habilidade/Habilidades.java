package br.com.cefetmg.batalhapokemon.model.habilidade;
import br.com.cefetmg.batalhapokemon.model.Pokemon;
import br.com.cefetmg.batalhapokemon.model.dtos.Ataque;

public interface Habilidades {
    default void aoAtacar(Pokemon usuario, Pokemon alvo, Ataque golpe) {}
    default double modificarDanoRecebido(Pokemon defesor, Pokemon atacante, Ataque golpe, double dano) {
        return dano;
    }
    default double modificarDanoCausado(Pokemon atacante,Pokemon defensor ,Ataque golpe, double dano) {
        return dano;
    }
    default void aoFimDoTurno(Pokemon usuario) {}
    default void aoEntrarEmBatalha(Pokemon usuario, Pokemon oponente) {}
    default void aoReceberDano(Pokemon usuario, Pokemon alvo){}
}