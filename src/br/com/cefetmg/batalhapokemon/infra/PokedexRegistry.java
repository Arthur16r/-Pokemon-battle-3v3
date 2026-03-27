package br.com.cefetmg.batalhapokemon.infra;

import br.com.cefetmg.batalhapokemon.model.Pokemon;
import java.io.File;
import java.net.URL;
import java.util.*;

public class PokedexRegistry {
    // Mapa: Nome da Espécie -> Classe Java
    private static final Map<String, Class<? extends Pokemon>> REGISTRO = new HashMap<>();
    private static final Map<String, Class<? extends Pokemon>> REGISTRO_ESTAGIO3 = new HashMap<>();



    /**
     * Inicializa a Pokédex escaneando o pacote base e todos os subpacotes.
     * @param pacoteBase Ex: "br.com.cefetmg.batalhapokemon.model"
     */
    public static void inicializar(String pacoteBase) {
        REGISTRO.clear(); // Limpa registros anteriores se houver reinício
        REGISTRO_ESTAGIO3.clear();
        System.out.println("🔍 Iniciando varredura recursiva em: " + pacoteBase);

        try {
            Set<Class<?>> classesEncontradas = new HashSet<>();
            // Inicia a busca recursiva
            buscarClassesRecursivamente(pacoteBase, classesEncontradas);

            for (Class<?> clazz : classesEncontradas) {
                // Verifica se é filho de Pokemon e não é a própria classe Pokemon
                if (Pokemon.class.isAssignableFrom(clazz) && !clazz.equals(Pokemon.class)) {
                    registrarPokemonPorEstagio(clazz);

                }
            }
        } catch (Exception e) {
            System.err.println("Erro fatal ao inicializar a Pokédex: " + e.getMessage());
            e.printStackTrace();
        }

        System.out.println("✅ Pokédex carregada! Total de espécies base encontradas: " + REGISTRO.size());
    }

    private static void registrarPokemonPorEstagio(Class<?> clazz) {
    try {
        Pokemon temp = (Pokemon) clazz.getConstructor(String.class).newInstance("TEMP_CHECK");
        int estagio = temp.getNivelEvolucao();

        switch (estagio) {
            case 1:
                REGISTRO.put(temp.getEspecie(), (Class<? extends Pokemon>) clazz);
                break;

            case 3:
                REGISTRO_ESTAGIO3.put(temp.getEspecie(), (Class<? extends Pokemon>) clazz);
                break;

            default:
                // ignora estágio 2 (ou qualquer outro)
                break;
        }
    } catch (Exception e) {
        // ignora erros ou classes abstratas
    }
}


    /**
     * Método Recursivo que varre diretórios e subdiretórios buscando .class
     */
    private static void buscarClassesRecursivamente(String nomePacote, Set<Class<?>> classesDestino) throws Exception {
        String path = nomePacote.replace('.', '/');
        URL resource = Thread.currentThread().getContextClassLoader().getResource(path);

        if (resource == null) {
            // Pacote não existe ou está vazio
            return;
        }

        File diretorio = new File(resource.getFile());
        if (!diretorio.exists()) {
            return;
        }

        File[] arquivos = diretorio.listFiles();
        if (arquivos == null) return;

        for (File arquivo : arquivos) {
            if (arquivo.isDirectory()) {
                // RECURSIVIDADE: Se for pasta, mergulha nela adicionando ao nome do pacote
                // Ex: com.pokemon.model -> com.pokemon.model.fogo
                buscarClassesRecursivamente(nomePacote + "." + arquivo.getName(), classesDestino);
            } else {
                if (arquivo.getName().endsWith(".class")) {
                    // Remove a extensão .class para obter o nome da classe
                    String nomeClasse = nomePacote + '.' + arquivo.getName().substring(0, arquivo.getName().length() - 6);

                    try {
                        // Tenta carregar a classe
                        classesDestino.add(Class.forName(nomeClasse));
                    } catch (ClassNotFoundException e) {
                        // Ignora arquivos que não são classes carregáveis
                    }
                }
            }
        }
    }

        public static Pokemon criarEstagio1(String especie, String apelido) {
        return criarGenerico(REGISTRO, especie, apelido);
            }

    public static Pokemon criarEstagio3(String especie, String apelido) {
        return criarGenerico(REGISTRO_ESTAGIO3, especie, apelido);
    }

    private static Pokemon criarGenerico(Map<String, Class<? extends Pokemon>> mapa,
                                        String especie, String apelido) {
        Class<? extends Pokemon> classe = mapa.get(especie);
        if (classe == null) {
            throw new IllegalArgumentException("Espécie não encontrada: " + especie);
        }
        try {
            return classe.getConstructor(String.class).newInstance(apelido);
        } catch (Exception e) {
            throw new RuntimeException("Erro ao criar instância de " + especie, e);
        }
    }


    public static List<String> getEspeciesDisponiveis() {
        List<String> lista = new ArrayList<>(REGISTRO.keySet());
        Collections.sort(lista); // Retorna em ordem alfabética para o menu ficar bonito
        return lista;
    }

    public static List<String> getEspeciesDisponiveisEstag3() {
    List<String> lista = new ArrayList<>(REGISTRO_ESTAGIO3.keySet());
    Collections.sort(lista); // deixa em ordem alfabética
    return lista;
    }

}