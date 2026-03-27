package br.com.cefetmg.batalhapokemon.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Player {

    private String nome;
    private List<Pokemon> equipe;
    private Pokemon pokemonAtual;

    public Player(String nome) {
        this.nome = nome;
        this.equipe = new ArrayList<>(); // começa vazia
    }
    public String getNome(){
        return nome;
    }
    public Pokemon getPokemonAtual() {
        return pokemonAtual;
    }

    public void setPokemonAtual(Pokemon p) {
        this.pokemonAtual = p;
    }
      

    public void adicionarPokemon(Pokemon p) {
        if (equipe.size() < 3) {
            equipe.add(p);
        } else {
            System.out.println("A equipe já tem 3 Pokémon!");
        }
    }

    public List<Pokemon> getEquipe() {
        return equipe;
    }
    public Pokemon escolherPokemon(Scanner scanner) {

        System.out.println("Escolha um Pokémon:");

        for (int i = 0; i < equipe.size(); i++) {
            Pokemon p = equipe.get(i);
            System.out.println((i + 1) + " - " + p.getEspecie() + " (" + p.getApelido() + ")");
        }

        int escolha;
        while (true) {
            System.out.print("Número: ");
            escolha = scanner.nextInt();
            scanner.nextLine();

            if (escolha >= 1 && escolha <= equipe.size()) break;
            System.out.println("Escolha inválida! Tente novamente.");
        }

        return equipe.get(escolha - 1);

    }   

    public void trocarDePokemon(Scanner scanner, Pokemon pokemonAtual) {

        // 1. Verifica se todos os pokémon estão derrotados



        if (perdeu()) {
            System.out.println("Todos os seus Pokémon estão derrotados!");
            return ; // Sinaliza que o jogador perdeu
        }

        // 2. Exibe opções de troca
        System.out.println("\nEscolha um Pokémon para enviar para a batalha:");

        for (int i = 0; i < equipe.size(); i++) {
            Pokemon p = equipe.get(i);
            String status = p.estaVivo() ? "Vivo" : "Derrotado";

            // Marca o pokémon atual
            String atual = (p == pokemonAtual) ? " (ATUAL)" : "";

            System.out.println((i + 1) + " - " + p.getEspecie() + " (" + p.getApelido() + ") - " + status + atual);
        }

        // 3. Lê escolha válida
        while (true) {
            System.out.print("Número: ");
            int escolha = scanner.nextInt();
            scanner.nextLine();

            if (escolha < 1 || escolha > equipe.size()) {
                System.out.println("Escolha inválida! Tente novamente.");
                continue;
            }

            Pokemon escolhido = equipe.get(escolha - 1);

            if (!escolhido.estaVivo()) {
                System.out.println("Esse Pokémon está derrotado! Escolha outro.");
                continue;
            }

            if (escolhido == pokemonAtual) {
                System.out.println("Esse já está em campo! Escolha outro.");
                continue;
            }

            // Escolha válida
            pokemonAtual= escolhido;
        }
}
    public boolean perdeu() {
        return equipe.stream().noneMatch(Pokemon::estaVivo);
    }
}

