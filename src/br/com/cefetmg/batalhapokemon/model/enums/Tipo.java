package br.com.cefetmg.batalhapokemon.model.enums;

public enum Tipo {
    FOGO, AGUA, PLANTA, ELETRICO, NORMAL , DRAGAO, ESCURO , GELO , VOADOR ,TERRA , FADA  , FANTASMA ,METAL , PEDRA , LUTADOR , VENENO ,INSETO , PSIQUICO;

    /**
     * Calcula o multiplicador de dano.
     * @param tipoAtaque O tipo do movimento usado (ex: Água).
     * @param tipoDefensor O tipo do Pokémon que recebe o ataque (ex: Fogo).
     * @return 2.0 (Super Efetivo), 0.5 (Não muito efetivo), 1.0 (Neutro) ou 0.0 (Imune).
     */
    public static double obterMultiplicador(Tipo tipoAtaque, Tipo tipoDefensor) {
        // Switch Expression (Java 14+) - Retorna valor diretamente
        return switch (tipoAtaque) {
            case FOGO -> switch (tipoDefensor) {
                case PLANTA,METAL,GELO,INSETO -> 2.0; // Fogo queima Planta , METAL E INSETO E DERRETE GELO
                case AGUA, FOGO,DRAGAO,PEDRA -> 0.5; // Água apaga Fogo / Fogo resiste Fogo / Dragao resiste aos elementos/
                default -> 1.0;
            };
            case AGUA -> switch (tipoDefensor) {
                case FOGO,TERRA,PEDRA -> 2.0; // Água apaga Fogo
                case PLANTA, AGUA,DRAGAO -> 0.5; // Planta absorve Água
                default -> 1.0;
            };
            case PLANTA -> switch (tipoDefensor) {
                case AGUA,TERRA,PEDRA -> 2.0; // Planta absorve Água
                case FOGO, PLANTA,VOADOR,INSETO,VENENO,METAL,DRAGAO -> 0.5; // Fogo queima Planta
                default -> 1.0;
            };
            case ELETRICO -> switch (tipoDefensor) {
                case AGUA,VOADOR -> 2.0; // Água conduz eletricidade
                case PLANTA, ELETRICO -> 0.5;
                case TERRA -> 0.0;
                default -> 1.0;
            };
            case DRAGAO -> switch (tipoDefensor) {
                case DRAGAO -> 2.0; // dragao bate em dragao
                case METAL -> 0.5;
                case FADA -> 0.0; // FADA SAO COUNTERS DE DRAGÕES 
                default -> 1.0;
            };
            case ESCURO -> switch (tipoDefensor) {
                case PSIQUICO,FANTASMA -> 2.0;
                case LUTADOR,ESCURO,FADA -> 0.5;
                default -> 1.0;

            };
            case GELO -> switch (tipoDefensor) {
                case DRAGAO,VOADOR,TERRA,PLANTA -> 2.0;
                case METAL,FOGO,AGUA -> 0.5;                            
                default -> 1.0;
            };
            case VOADOR -> switch (tipoDefensor) {
                case LUTADOR,PLANTA,INSETO ->2.0;
                case PEDRA,METAL -> 0.5;
                default -> 1.0;
            };
            case LUTADOR -> switch (tipoDefensor) {
                case NORMAL,GELO,PEDRA,METAL,ESCURO -> 2.0; // Luta quebra rochas, gelo e aço
                case VENENO,VOADOR,PSIQUICO,FADA -> 0.5; // Voadores desviam, Fada resiste
                case FANTASMA -> 0.0; // Não acerta Fantasma
                default -> 1.0;
            };

            case TERRA -> switch (tipoDefensor) {
                case FOGO,ELETRICO,VENENO,PEDRA,METAL-> 2.0; // Terra enterra fogo, eletrico e veneno
                case PLANTA,INSETO -> 0.5; // Planta bloqueia terra
                case VOADOR -> 0.0; // Terra não atinge voadores
                default -> 1.0;
            };

            case PEDRA -> switch (tipoDefensor) {
                case FOGO,GELO,VOADOR,INSETO -> 2.0; // Pedra quebra gelo e derruba voadores
                case LUTADOR,TERRA,METAL -> 0.5; // Pedra perde para força bruta
                default -> 1.0;
            };

            case PSIQUICO -> switch (tipoDefensor) {
                case LUTADOR,VENENO -> 2.0; // Psíquico controla lutadores e veneno
                case METAL,PSIQUICO -> 0.5; // Aço resiste impacto psíquico
                case ESCURO -> 0.0; // Não afeta escuro
                default -> 1.0;
            };

            case INSETO -> switch (tipoDefensor) {
                case PLANTA,PSIQUICO,ESCURO -> 2.0; // Inseto incomoda plantas e psíquicos
                case FOGO,LUTADOR,VENENO,VOADOR,FANTASMA,METAL,FADA -> 0.5;
                default -> 1.0;
            };

            case FANTASMA -> switch (tipoDefensor) {
                case PSIQUICO,FANTASMA -> 2.0; // Fantasma bate fantasma
                case ESCURO -> 0.5;
                case NORMAL -> 0.0; // Não acerta normal
                default -> 1.0;
            };

            case VENENO -> switch (tipoDefensor) {
                case PLANTA,FADA -> 2.0; // Veneno destrói planta e fada
                case TERRA,PEDRA,FANTASMA,VENENO -> 0.5;
                case METAL -> 0.0; // Não afeta aço
                default -> 1.0;
            };

            case METAL -> switch (tipoDefensor) {
                case GELO,FADA,PEDRA -> 2.0; // Aço destrói gelo e fada
                case FOGO,AGUA,ELETRICO,METAL -> 0.5;
                default -> 1.0;
            };

            case FADA -> switch (tipoDefensor) {
                case LUTADOR,DRAGAO,ESCURO -> 2.0; // Fada countera dragão
                case FOGO,VENENO,METAL -> 0.5;
                default -> 1.0;
            };

            // Normal geralmente é neutro, mas bate fraco em Pedra/Aço (não listados aqui)
            default -> 1.0;
        };
    }
}

