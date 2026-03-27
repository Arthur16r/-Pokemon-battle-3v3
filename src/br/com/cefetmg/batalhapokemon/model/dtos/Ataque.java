package br.com.cefetmg.batalhapokemon.model.dtos;

import br.com.cefetmg.batalhapokemon.model.enums.Tipo;

// Java 21: Records são ótimos para DTOs simples como Ataques
// DTO: Data Transfer Object, objeto de transferencia de dados
// tipo atk se for 1 = ataque special , 0 = fisico
public record Ataque(String nome, int poder, Tipo tipo , int tipo_atk) {
}