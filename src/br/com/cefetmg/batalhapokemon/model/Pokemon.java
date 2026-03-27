package br.com.cefetmg.batalhapokemon.model;

import br.com.cefetmg.batalhapokemon.model.dtos.Ataque;
import br.com.cefetmg.batalhapokemon.model.enums.Tipo;
import br.com.cefetmg.batalhapokemon.model.enums.Status;
import br.com.cefetmg.batalhapokemon.model.habilidade.Habilidades;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;

public abstract class Pokemon {
    // Atributos fixos
    private String apelido;
    protected String especie;
    protected Tipo tipo;
    protected String habilidade;
    protected int nivelEvolucao; // 1 (Base), 2, 3 (Max)
    
    // Status dinâmicos
    protected double vida;
    protected double vidaMaxima;
    protected double ataque;
    protected double defesa;
    protected double ataque_especial;
    protected double defesa_especial;
    protected double velocidade;

    // Lógica do Trabalho
    protected int experiencia = 0;
    protected int pocoes = 0; // Começa com 0
    protected int contadorAtaquesBemSucedidos = 0;

    private List<Habilidades> habilidades = new ArrayList<>();
    private List<Ataque> ataques = new ArrayList<>();
    private EnumMap<Status, Integer> estagios = new EnumMap<>(Status.class);


    public Pokemon(String apelido, String especie,String habilidade, Tipo tipo, int nivelEvolucao, double vidaMaxima, double ataque, double defesa, double ataque_especial,double defesa_especial, double velocidade) {
        this.apelido = apelido;
        this.especie = especie;
        this.tipo = tipo;
        this.habilidade = habilidade;
        this.nivelEvolucao = nivelEvolucao;
        this.vidaMaxima = vidaMaxima;
        this.vida = vidaMaxima;
        this.ataque = ataque;
        this.defesa = defesa;
        this.ataque_especial = ataque_especial;
        this.defesa_especial= defesa_especial;
        this.velocidade = velocidade;
        for (Status s : Status.values()) {
            estagios.put(s, 0);
            }
    }

    // --- Lógica de Batalha ---

    public void atacar(Pokemon oponente, Ataque golpe) {
        System.out.printf("⚔️ %s usou %s!%n", this.apelido, golpe.nome());

        double multiplicador = Tipo.obterMultiplicador(golpe.tipo(), oponente.getTipo());
       
        // Feedback visual e Cálculo de XP
        int xpGanho = 15; // XP Neutro padrão
        if (multiplicador > 1.0) {
            System.out.println("🔥 Foi super efetivo!");
            xpGanho = 20;
        } else if (multiplicador < 1.0 && multiplicador > 0) {
            System.out.println("🛡️ Não foi muito efetivo...");
            xpGanho = 10;
        } else {
            System.out.println("😐 Dano normal.");
        }
        int tipoDeatk=golpe.tipo_atk();
        double danoReal;
        if (tipoDeatk == 0){
            // Dano: (Atk * Poder / 20) - (Def / 3) * Multiplicador
            double defesa = Math.max(oponente.getDefesa(), 75);
            double danoBase = (this.ataque * (double) golpe.poder() );
             danoReal = Math.max(1, (danoBase /(defesa )) * multiplicador);
            for (Habilidades h : oponente.getHabilidades()) {
                danoReal = h.modificarDanoRecebido(oponente,this,golpe,danoReal);
                }
            for (Habilidades h : this.getHabilidades()) {
                danoReal = h.modificarDanoCausado(this,oponente,golpe,danoReal);
                }
            }
        else{
            // Dano: (Atk * Poder / 20) - (Def / 3) * Multiplicador
            double defesa_especial = Math.max(oponente.getDefesaespecial(), 75);
            double danoBase = (this.ataque_especial * (double) golpe.poder() );
            danoReal = Math.max(1, (danoBase / (defesa_especial )) * multiplicador);
            for (Habilidades h : oponente.getHabilidades()) {
                danoReal = h.modificarDanoRecebido(oponente,this,golpe,danoReal);
                }
            for (Habilidades h : this.getHabilidades()) {
                danoReal = h.modificarDanoCausado(this,oponente,golpe,danoReal);
                }
            
        }

        oponente.receberDano(danoReal);
        for (Habilidades h : oponente.getHabilidades()) {
                h.aoReceberDano(oponente, this);
        }

        // Lógica de Recompensa (Poção e XP)
        this.contadorAtaquesBemSucedidos++;
        if (this.contadorAtaquesBemSucedidos % 2 == 0) {
            this.pocoes++;
            System.out.println("💊 " + this.apelido + " ganhou uma Poção de Cura por bons ataques!");
        }

        ganharExperiencia(xpGanho);
    }

    public void receberDano(double dano) {
        this.vida = Math.round(this.vida * 100.0) / 100.0;
        this.vida -= dano;
        System.out.printf("💥 %s recebeu %.1f de dano. (VIDA: %.1f/%.1f)%n", this.apelido, dano, Math.max(0, this.vida), this.vidaMaxima);
    }

    public boolean usarPocao() {
        if (this.pocoes > 0) {
            this.pocoes--;
            double cura = 70.0;
            this.vida = Math.round(this.vida * 100.0) / 100.0;
            this.vida += cura;
            if (this.vida > this.vidaMaxima) this.vida = this.vidaMaxima;
            System.out.printf("✨ %s usou uma poção! Recuperou %.1f VIDA. (Restam %d poções)%n", this.apelido, cura, this.pocoes);
            return true;
        } else {
            System.out.println("❌ Você não tem poções!");
            return false;
        }
    }

    // --- Lógica de Evolução ---

    private void ganharExperiencia(int xp) {
        this.experiencia += xp;
        System.out.printf("🎓 %s ganhou %d XP. (Total: %d/100)%n", this.apelido, xp, this.experiencia);
    }

    /**
     * Verifica se deve evoluir. Se sim, retorna a NOVA instância.
     * Se não, retorna 'this' (a própria instância atual).
     */
    public Pokemon tentarEvoluir() {
        if (this.experiencia >= 100 && this.nivelEvolucao < 3) {
            System.out.println("\n✨✨ O QUE? " + this.apelido + " ESTÁ EVOLUINDO! ✨✨");
            Pokemon evoluido = evoluir(); // Método abstrato implementado pelos filhos

            // Transfere o estado importante
            evoluido.pocoes = this.pocoes;
            // Reseta XP ou transfere excedente (opcional, aqui reseta para o novo nível)
            evoluido.experiencia = 0;

            // Mantém a porcentagem de vida atual ou cura? Vamos curar na evolução (bônus)
            System.out.println("🎉 " + this.apelido + " se tornou um " + evoluido.especie + "!\n");
            return evoluido;
        }
        return this;
    }
    
    public void alterarEstagio(Status status, int delta) {
        int atual = estagios.get(status);
        int novo = Math.max(-6, Math.min(6, atual + delta));
        estagios.put(status, novo);
    }
    private double aplicarEstagio(double base, int estagio) {
    if (estagio >= 0) {
        return base * (2.0 + estagio) / 2.0;
    } else {
        return base * 2.0 / (2.0 - estagio);
    }
    }
    

    public void adicionarHabilidade(Habilidades h) {
                habilidades.add(h);
        }

    public List<Habilidades> getHabilidades() {
        return habilidades;
    }

    // Métodos abstratos e auxiliares
    public abstract Pokemon evoluir();
    public abstract void realizarSom();

    public void adicionarAtaque(Ataque a) { ataques.add(a); }

    // Getters
    public boolean estaVivo() { return vida > 0; }
    public double getVelocidade() {
        return aplicarEstagio(velocidade, estagios.get(Status.VELOCIDADE));
    }   
    public double getAtaque() {
        return aplicarEstagio(ataque, estagios.get(Status.ATAQUE));
    }
    public String getApelido() { return apelido; }
    public String getEspecie() { return especie; }
    public String getHabilidade() {return habilidade; }
    public List<Ataque> getAtaques() { return ataques; }
    public double getDefesa() {
        return aplicarEstagio(defesa, estagios.get(Status.DEFESA));
    }
    public Tipo getTipo() { return tipo; }
    public int getNivelEvolucao() { return nivelEvolucao; }
    public double getDefesaespecial() {
        return aplicarEstagio(defesa_especial, estagios.get(Status.DEFESA_ESPECIAL));
    }
    public double getataque_especial() {
        return aplicarEstagio(ataque_especial, estagios.get(Status.ATAQUE_ESPECIAL));
    }
    public int getPocoes() { return pocoes; }
    public double getVida() { return vida; }
    public double getVidaMaxima() {
        return this.vidaMaxima;
    }

    // Construtor protegido para cópia de dados na evolução
    protected void copiarDados(Pokemon antigo) {
        this.pocoes = antigo.pocoes;
        // Vida enche na evolução
    }

    @Override
    public String toString() {
        return "Pokemon: " + apelido + " (" + especie + ") | VIDA: " + vida + "/" + vidaMaxima;
    }

}