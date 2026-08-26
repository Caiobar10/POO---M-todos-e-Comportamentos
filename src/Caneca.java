/**
 * Representa uma caneca do mundo real.
 * O estado da caneca (conteudoMl e limpa) so pode ser alterado
 * pelos metodos de comportamento, que validam as regras de negocio.
 */
public class Caneca {

    // ===== Atributos (encapsulados) =====
    private String modelo;
    private String cor;
    private int capacidadeMl;   // capacidade maxima da caneca
    private int conteudoMl;     // quanto de liquido tem agora (estado)
    private boolean limpa;      // se a caneca esta limpa (estado)

    // ===== Construtor =====
    public Caneca(String modelo, String cor, int capacidadeMl) {
        this.modelo = modelo;
        this.cor = cor;
        // regra de negocio: uma caneca nao pode ter capacidade <= 0
        if (capacidadeMl <= 0) {
            System.out.println("[ERRO] Capacidade invalida. Assumindo 300ml como padrao.");
            this.capacidadeMl = 300;
        } else {
            this.capacidadeMl = capacidadeMl;
        }
        this.conteudoMl = 0;
        this.limpa = true;
    }

    // ===== Metodo de comportamento 1 =====
    /**
     * Enche a caneca com uma quantidade de liquido.
     * Regras: quantidade tem que ser positiva, a caneca precisa estar limpa
     * e o total nao pode passar da capacidade (nao pode transbordar).
     */
    public boolean encher(int ml) {
        if (ml <= 0) {
            System.out.println("[REGRA] Quantidade invalida: " + ml + "ml. Informe um valor maior que zero.");
            return false;
        }
        if (!this.limpa) {
            System.out.println("[REGRA] A caneca esta suja. Lave antes de encher.");
            return false;
        }
        if (this.conteudoMl + ml > this.capacidadeMl) {
            int espacoLivre = this.capacidadeMl - this.conteudoMl;
            System.out.println("[REGRA] Nao cabe " + ml + "ml. Espaco livre: " + espacoLivre + "ml.");
            return false;
        }
        this.conteudoMl += ml;
        System.out.println("[OK] Caneca cheia com +" + ml + "ml. Conteudo atual: " + this.conteudoMl + "ml.");
        return true;
    }

    // ===== Metodo de comportamento 2 =====
    /**
     * Bebe uma quantidade de liquido da caneca.
     * Regras: quantidade positiva e nunca beber mais do que existe
     * (o conteudo nunca pode ficar negativo). Beber suja a caneca.
     */
    public boolean beber(int ml) {
        if (ml <= 0) {
            System.out.println("[REGRA] Quantidade invalida: " + ml + "ml.");
            return false;
        }
        if (ml > this.conteudoMl) {
            System.out.println("[REGRA] Nao da para beber " + ml + "ml. So tem " + this.conteudoMl + "ml na caneca.");
            return false;
        }
        this.conteudoMl -= ml;
        this.limpa = false; // usou, sujou
        System.out.println("[OK] Bebeu " + ml + "ml. Restam " + this.conteudoMl + "ml.");
        return true;
    }

    // ===== Metodo de comportamento 3 =====
    /**
     * Lava a caneca. Regra: so pode lavar se estiver vazia,
     * senao o liquido seria descartado sem controle.
     */
    public boolean lavar() {
        if (this.conteudoMl > 0) {
            System.out.println("[REGRA] Esvazie a caneca antes de lavar (" + this.conteudoMl + "ml dentro).");
            return false;
        }
        if (this.limpa) {
            System.out.println("[INFO] A caneca ja esta limpa.");
            return false;
        }
        this.limpa = true;
        System.out.println("[OK] Caneca lavada.");
        return true;
    }

    // ===== Metodo auxiliar =====
    public void exibirStatus() {
        System.out.println("Caneca " + modelo + " (" + cor + ") | "
                + conteudoMl + "/" + capacidadeMl + "ml | "
                + (limpa ? "limpa" : "suja"));
    }

    // ===== Getters (leitura sem quebrar o encapsulamento) =====
    public String getModelo() { return modelo; }
    public String getCor() { return cor; }
    public int getCapacidadeMl() { return capacidadeMl; }
    public int getConteudoMl() { return conteudoMl; }
    public boolean isLimpa() { return limpa; }
}
