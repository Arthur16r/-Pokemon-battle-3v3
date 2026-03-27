import br.com.cefetmg.batalhapokemon.infra.PokedexRegistry;
import br.com.cefetmg.batalhapokemon.model.Pokemon;
import br.com.cefetmg.batalhapokemon.model.dtos.Ataque;
import br.com.cefetmg.batalhapokemon.model.habilidade.Habilidades;
import br.com.cefetmg.batalhapokemon.model.Player;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        // 1. Inicializa e descobre Pokémons (apenas nível 1)
        PokedexRegistry.inicializar("br.com.cefetmg.batalhapokemon.model");
        List<String> especies = PokedexRegistry.getEspeciesDisponiveis();

        List<String> especiesEstag3=PokedexRegistry.getEspeciesDisponiveisEstag3();

        if (especies.isEmpty()) {
            System.err.println("Nenhum Pokémon encontrado no pacote. Verifique as classes.");
            return;
        }

        int opcao;
        while(true){
            System.out.println("=== QUAL MODO DE JOGO VOCE QUER JOGAR ? ===");
            System.out.println("1- BATLE PLAYER X PLAYER ");
            System.out.println("2- BATTLE POKÉMON JAVA 21 ");
            opcao = scanner.nextInt();
            scanner.nextLine(); 
            if (opcao == 1 || opcao == 2) {
            break; // opção válida → sair do while
                }
            System.out.println("Opção inválida! Tente novamente.\n");
        }
        if(opcao==1){

            System.out.println("=== BATLE PLAYER X PLAYER ===");
            //escolhas do jogador numero 1 
            System.out.println("=== ESCOLHAS DO JOGADOR 1 ===");
            System.out.println("Qual o seu NICKNAME?");
            String name = scanner.nextLine();
            Player jogador1 = new Player(name);
            
            System.out.println("Escolha seus 3 parceiros:");
            
           


            for (int i = 0; i < especiesEstag3.size(); i++) {
                System.out.println((i + 1) + ". " + especiesEstag3.get(i));
            }
            for (int i =0;i<3;i++){
                System.out.print("Digite o número do seu "+(i+1) + " Pokémon escolhido: ");
                int escolha = scanner.nextInt();
                scanner.nextLine(); // Consumir quebra de linha
                String escolhaFeita = especiesEstag3.get(escolha - 1);
                System.out.print("Dê um apelido para ele: ");
                String apelidoJog1 = scanner.nextLine();
                Pokemon pokes1 = PokedexRegistry.criarEstagio3(escolhaFeita, apelidoJog1);
                jogador1.adicionarPokemon(pokes1);
            }
            System.out.println("Sua equipe ficou:");
            for (Pokemon p : jogador1.getEquipe()) {
                System.out.println("- " + p.getEspecie() + " (" + p.getApelido() + ")");
            }


            //escolhas do jogador numero 2
            System.out.println("=== ESCOLHAS DO JOGADOR 2 ===");
            System.out.println("Qual o seu NICKNAME?");
            String name2 = scanner.nextLine();
            Player jogador2 = new Player(name2);

            System.out.println("Escolha seus 3 parceiros:");
            for (int i = 0; i < especiesEstag3.size(); i++) {
                System.out.println((i + 1) + ". " + especiesEstag3.get(i));
            }
            for (int i =0;i<3;i++){
                System.out.print("Digite o número do "+(i+1)+ " Pokémon escolhido: ");
                int escolha = scanner.nextInt();
                scanner.nextLine(); // Consumir quebra de linha
                String escolhaFeita = especiesEstag3.get(escolha - 1);
                System.out.print("Dê um apelido para ele: ");
                String apelidoJog2 = scanner.nextLine();
                Pokemon pokes2 = PokedexRegistry.criarEstagio3(escolhaFeita, apelidoJog2);
                jogador2.adicionarPokemon(pokes2);
            }
            System.out.println("Sua equipe ficou:");
            for (Pokemon p : jogador2.getEquipe()) {
                System.out.println("- " + p.getEspecie() + " (" + p.getApelido() + ")");
            }


            System.out.println("\n-------------------------------------------");
            System.out.println("BATALHA INICIADA: " + jogador1.getNome() + " VS " + jogador2.getNome());
            System.out.println("-------------------------------------------");
            System.out.println(" O "+jogador1.getNome()+"Deve escolher o pokemon que deseja começar:");
            Pokemon pokemonInicialJ1=jogador1.escolherPokemon(scanner);
            System.out.println(" O "+jogador2.getNome()+"Deve escolher o pokemon que deseja começar:");
            Pokemon pokemonInicialJ2=jogador2.escolherPokemon(scanner);
            jogador1.setPokemonAtual(pokemonInicialJ1);
            jogador2.setPokemonAtual(pokemonInicialJ2);
            
            // 4. Definição de quem começa (Velocidade)
            boolean turnoPlayer1 = jogador1.getPokemonAtual().getVelocidade() >= jogador2.getPokemonAtual().getVelocidade();
            while(!jogador1.perdeu() && !jogador2.perdeu()){
                System.out.println("\n>>> Status Atual <<<");
                System.out.printf("👤 %s (%s): %.0f/%.0f VIDA | %d Poções\n", jogador1.getPokemonAtual().getApelido(), jogador1.getPokemonAtual().getEspecie(), jogador1.getPokemonAtual().getVida(), jogador1.getPokemonAtual().getVidaMaxima(), jogador1.getPokemonAtual().getPocoes());
                System.out.printf("🤖 %s (%s): %.0f/%.0f VIDA | %d Poções\n", jogador2.getPokemonAtual().getApelido(), jogador2.getPokemonAtual().getEspecie(), jogador2.getPokemonAtual().getVida(), jogador2.getPokemonAtual().getVidaMaxima(), jogador2.getPokemonAtual().getPocoes());
                System.out.println("-------------------------------------------");


                if (turnoPlayer1){
                    if (!jogador1.getPokemonAtual().estaVivo()){
                            turnoPlayer1 = jogador1.getPokemonAtual().getVelocidade() >= jogador2.getPokemonAtual().getVelocidade();
                            jogador1.trocarDePokemon(scanner,jogador1.getPokemonAtual());
                            for (Habilidades h : jogador1.getPokemonAtual().getHabilidades()) {
                                h.aoEntrarEmBatalha(jogador1.getPokemonAtual(),jogador2.getPokemonAtual());
                            }
                            
                        }
                    realizarTurnoJogadorxjogador(scanner, jogador1.getPokemonAtual(), jogador2.getPokemonAtual(),jogador1);
                    for (Habilidades h : jogador1.getPokemonAtual().getHabilidades()) {
                                h.aoFimDoTurno(jogador1.getPokemonAtual());
                            }
                    turnoPlayer1 = jogador1.getPokemonAtual().getVelocidade() >= jogador2.getPokemonAtual().getVelocidade();


                }else{
                    if (!jogador2.getPokemonAtual().estaVivo()){
                        turnoPlayer1 = jogador1.getPokemonAtual().getVelocidade() >= jogador2.getPokemonAtual().getVelocidade();
                        jogador2.trocarDePokemon(scanner, jogador2.getPokemonAtual());
                        for (Habilidades h : jogador2.getPokemonAtual().getHabilidades()) {
                                h.aoEntrarEmBatalha(jogador2.getPokemonAtual(),jogador1.getPokemonAtual());
                            }
                    }
                    realizarTurnoJogadorxjogador(scanner, jogador2.getPokemonAtual(), jogador1.getPokemonAtual(),jogador2);
                    for (Habilidades h : jogador2.getPokemonAtual().getHabilidades()) {
                                h.aoFimDoTurno(jogador2.getPokemonAtual());
                            }
                    turnoPlayer1 = jogador1.getPokemonAtual().getVelocidade() >= jogador2.getPokemonAtual().getVelocidade();

                }
                turnoPlayer1 = !turnoPlayer1;
                try { Thread.sleep(1500); } catch (InterruptedException e) {} // Pausa dramática
            }
            System.out.println("\n===========================================");
            if (jogador2.perdeu()) {
                System.out.println("🏆 VITÓRIA! \n" + jogador1.getNome() + " venceu a batalha!");
            } else {
                System.out.println("🏆 VITÓRIA! " + jogador2.getNome() + " venceu a batalha!");
            }
            System.out.println("===========================================");
    }
    else if(opcao ==2){

            ///AQUi  LOGICA CONTRA O COMPUTADOR
            System.out.println("=== BATTLE POKÉMON JAVA 21 ===");

            // 2. Escolha do Jogador
            System.out.println("Escolha seu parceiro:");
            for (int i = 0; i < especies.size(); i++) {
                System.out.println((i + 1) + ". " + especies.get(i));
            }

            System.out.print("Digite o número do Pokémon: ");
            int escolha = scanner.nextInt();
            scanner.nextLine(); // Consumir quebra de linha
            String especieJog = especies.get(escolha - 1);

            System.out.print("Dê um apelido para ele: ");
            String apelidoJog = scanner.nextLine();

            Pokemon player = PokedexRegistry.criarEstagio1(especieJog, apelidoJog);

            // --- 3. Escolha do Computador (LÓGICA ALTERADA) ---

            // Criamos uma lista de opções para o Bot, copiando a lista original
            List<String> opcoesBot = new ArrayList<>(especies);

            // Removemos a espécie que o jogador escolheu
            opcoesBot.remove(especieJog);

            String especieBot;

            // Verificação de segurança: Se só existe 1 tipo de pokémon no sistema (ex: Só criou Charmander),
            // o Bot é obrigado a jogar com ele também, senão a lista fica vazia e dá erro.
            if (opcoesBot.isEmpty()) {
                System.out.println("⚠️ Aviso: Apenas uma espécie registrada no sistema. O Rival usará a mesma espécie.");
                especieBot = especieJog;
            } else {
                // Sorteia da lista filtrada
                especieBot = opcoesBot.get(random.nextInt(opcoesBot.size()));
            }

            Pokemon bot = PokedexRegistry.criarEstagio1(especieBot, "Rival " + especieBot);

            System.out.println("\n-------------------------------------------");
            System.out.println("BATALHA INICIADA: " + player.getApelido() + " VS " + bot.getApelido());
            System.out.println("-------------------------------------------");

            // 4. Definição de quem começa (Velocidade)
            boolean turnoPlayer = player.getVelocidade() >= bot.getVelocidade();
            if (player.getVelocidade() == bot.getVelocidade()) turnoPlayer = random.nextBoolean(); // Desempate aleatório

            // LOOP DE BATALHA
            while (player.estaVivo() && bot.estaVivo()) {
                System.out.println("\n>>> Status Atual <<<");
                System.out.printf("👤 %s (%s): %.0f/%.0f VIDA | %d Poções\n", player.getApelido(), player.getEspecie(), player.getVida(), player.getVidaMaxima(), player.getPocoes());
                System.out.printf("🤖 %s (%s): %.0f/%.0f VIDA | %d Poções\n", bot.getApelido(), bot.getEspecie(), bot.getVida(), bot.getVidaMaxima(), bot.getPocoes());
                System.out.println("-------------------------------------------");

                if (turnoPlayer) {
                    realizarTurnoJogador(scanner, player, bot);
                } else {
                    realizarTurnoBot(bot, player);
                }

                // Checagem de morte antes da evolução
                if (!bot.estaVivo() || !player.estaVivo()) break;

                // Checagem de Evolução Automática
                // ATENÇÃO: Se evoluir, a variável player/bot passa a apontar para o novo objeto
                player = player.tentarEvoluir();
                bot = bot.tentarEvoluir();

                // Alterna o turno
                turnoPlayer = !turnoPlayer;

                try { Thread.sleep(1500); } catch (InterruptedException e) {} // Pausa dramática
            }

            // Fim de jogo
            System.out.println("\n===========================================");
            if (player.estaVivo()) {
                System.out.println("🏆 VITÓRIA! \n" + player.getApelido() + " venceu a batalha!");
                player.realizarSom();
            } else {
                System.out.println("💀 DERROTA... " + player.getApelido() + " desmaiou.");
            }
            System.out.println("===========================================");
        }
    }

    private static void realizarTurnoJogador(Scanner scanner, Pokemon atacante, Pokemon alvo) {
        System.out.println("\n SUA VEZ! O que deseja fazer?");
        System.out.println("1. Atacar");
        System.out.println("2. Curar (Custo: 1 Poção)");

        int acao = 0;
        try {
            acao = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) { acao = 1; }

        if (acao == 2) {
            boolean curou = atacante.usarPocao();
            if (!curou) {
                // Se não tinha poção, perdeu a vez de atacar? Ou volta o menu?
                // Para simplificar o código didático, se tentar curar sem poção, perde o turno atacando automaticamente com golpe fraco ou apenas perde a vez.
                // Vamos forçar ataque se não tiver poção para não travar o jogo.
                System.out.println("Atacando por falta de poções...");
                selecionarAtaque(scanner, atacante, alvo);
            }
        } else {
            selecionarAtaque(scanner, atacante, alvo);
        }
    }

    private static void selecionarAtaque(Scanner scanner, Pokemon atacante, Pokemon alvo) {
        System.out.println("Escolha o ataque:");
        List<Ataque> ataques = atacante.getAtaques();
        for (int i = 0; i < ataques.size(); i++) {
            System.out.println((i + 1) + ". " + ataques.get(i).nome() + " (Poder: " + ataques.get(i).poder() + " | Tipo: " + ataques.get(i).tipo() + ")");
        }

        int index = 0;
        try {
            index = Integer.parseInt(scanner.nextLine()) - 1;
        } catch (NumberFormatException e) {}

        if (index < 0 || index >= ataques.size()) index = 0; // Default attack

        atacante.atacar(alvo, ataques.get(index));
    }

    private static void realizarTurnoBot(Pokemon atacante, Pokemon alvo) {
        System.out.println("\n🤖 Vez do Computador...");

        // IA Simples: Se vida < 30% e tem poção, cura. Senão, ataca aleatoriamente.
        if (atacante.getVida() < (atacante.getVidaMaxima() * 0.3) && atacante.getPocoes() > 0) {
            atacante.usarPocao();
        } else {
            List<Ataque> ataques = atacante.getAtaques();
            Ataque ataqueEscolhido = ataques.get(new Random().nextInt(ataques.size()));
            atacante.atacar(alvo, ataqueEscolhido);
        }
    }


    private static void realizarTurnoJogadorxjogador(Scanner scanner, Pokemon atacante, Pokemon alvo,Player jogadorAcao) {
        System.out.println("\n Vez do "+ jogadorAcao.getNome()+"! O que deseja fazer?");
        System.out.println("1. Atacar");
        System.out.println("2. Curar (Custo: 1 Poção)");
        System.out.println("3. Trocar de Pokemon");

        int acao = 0;
        try {
            acao = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) { acao = 1; }

        if (acao == 2) {
            boolean curou = atacante.usarPocao();
            if (!curou) {
                // Se não tinha poção, perdeu a vez de atacar? Ou volta o menu?
                // Para simplificar o código didático, se tentar curar sem poção, perde o turno atacando automaticamente com golpe fraco ou apenas perde a vez.
                // Vamos forçar ataque se não tiver poção para não travar o jogo.
                System.out.println("Atacando por falta de poções...");
                selecionarAtaque(scanner, atacante, alvo);
            }
        } 
        if(acao == 1) {
            selecionarAtaque(scanner, atacante, alvo);
        }
        if(acao == 3){

            jogadorAcao.trocarDePokemon(scanner, atacante);
            for (Habilidades h : atacante.getHabilidades()) {
                                h.aoEntrarEmBatalha(atacante, alvo);
                            }
            return;
        }
    }
}