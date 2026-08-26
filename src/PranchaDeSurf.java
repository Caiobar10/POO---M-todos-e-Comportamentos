/**
 * Representa uma prancha de surf do mundo real.
 * O estado (parafinada, naAgua e integridade) so muda pelos metodos
 * de comportamento, que validam as regras de negocio.
 */
public class PranchaDeSurf {

    // ===== Atributos (encapsulados) =====
    private String modelo;
    private double tamanhoPes;      // ex: 6.2 pes
    private int quilhas;            // quantidade de quilhas
    private boolean parafinada;     // estado
    private boolean naAgua;         // estado
    private int integridade;        // 0 a 100 (estado de conservacao)

    private static final int INTEGRIDADE_MINIMA_PARA_SURFAR = 30;

    // ===== Construtor =====
    public PranchaDeSurf(String modelo, double tamanhoPes, int quilhas) {
        this.modelo = modelo;
        // regra de negocio: prancha entre 4 e 12 pes
        if (tamanhoPes < 4.0 || tamanhoPes > 12.0) {
            System.out.println("[ERRO] Tamanho invalido (" + tamanhoPes + " pes). Assumindo 6.0 pes.");
            this.tamanhoPes = 6.0;
        } else {
            this.tamanhoPes = tamanhoPes;
        }
        // regra de negocio: de 1 a 5 quilhas
        if (quilhas < 1 || quilhas > 5) {
            System.out.println("[ERRO] Quantidade de quilhas invalida. Assumindo 3.");
            this.quilhas = 3;
        } else {
            this.quilhas = quilhas;
        }
        this.parafinada = false;
        this.naAgua = false;
        this.integridade = 100;
    }

    // ===== Metodo de comportamento 1 =====
    /**
     * Passa parafina no deck da prancha.
     * Regras: nao da para parafinar dentro da agua nem parafinar duas vezes.
     */
    public boolean passarParafina() {
        if (this.naAgua) {
            System.out.println("[REGRA] Saia da agua antes de passar parafina.");
            return false;
        }
        if (this.parafinada) {
            System.out.println("[INFO] A prancha ja esta parafinada.");
            return false;
        }
        this.parafinada = true;
        System.out.println("[OK] Parafina aplicada. Prancha pronta para o mar.");
        return true;
    }

    // ===== Metodo de comportamento 2 =====
    /**
     * Entra na agua com a prancha.
     * Regras: precisa estar parafinada, com integridade minima e fora da agua.
     */
    public boolean entrarNaAgua() {
        if (this.naAgua) {
            System.out.println("[REGRA] A prancha ja esta na agua.");
            return false;
        }
        if (!this.parafinada) {
            System.out.println("[REGRA] Sem parafina o pe escorrega. Parafine antes de entrar.");
            return false;
        }
        if (this.integridade < INTEGRIDADE_MINIMA_PARA_SURFAR) {
            System.out.println("[REGRA] Integridade em " + this.integridade + "%. Repare a prancha antes de surfar.");
            return false;
        }
        this.naAgua = true;
        System.out.println("[OK] Caiu na agua com a " + this.modelo + ".");
        return true;
    }

    // ===== Metodo de comportamento 3 =====
    /**
     * Pega uma onda de determinada altura (em metros).
     * Regras: precisa estar na agua, altura entre 0.5m e 10m,
     * e o desgaste nunca deixa a integridade abaixo de 0.
     */
    public boolean pegarOnda(double alturaMetros) {
        if (!this.naAgua) {
            System.out.println("[REGRA] A prancha esta na areia. Entre na agua primeiro.");
            return false;
        }
        if (alturaMetros < 0.5 || alturaMetros > 10.0) {
            System.out.println("[REGRA] Altura de onda invalida: " + alturaMetros + "m (aceito: 0.5m a 10m).");
            return false;
        }
        int desgaste = (int) Math.ceil(alturaMetros * 3);
        this.integridade -= desgaste;
        if (this.integridade < 0) {
            this.integridade = 0; // o estado nunca fica inconsistente
        }
        System.out.println("[OK] Dropou uma onda de " + alturaMetros + "m. Desgaste: -" + desgaste
                + "%. Integridade: " + this.integridade + "%.");
        if (this.integridade < INTEGRIDADE_MINIMA_PARA_SURFAR) {
            System.out.println("[ALERTA] Integridade baixa. Volte para a areia e repare a prancha.");
        }
        return true;
    }

    // ===== Metodo de comportamento 4 =====
    /**
     * Sai da agua. Regra: so sai quem esta na agua. Sair remove a parafina util.
     */
    public boolean sairDaAgua() {
        if (!this.naAgua) {
            System.out.println("[REGRA] A prancha nao esta na agua.");
            return false;
        }
        this.naAgua = false;
        this.parafinada = false; // a parafina sai com o uso e a agua
        System.out.println("[OK] Prancha de volta na areia.");
        return true;
    }

    // ===== Metodo de comportamento 5 =====
    /**
     * Repara a prancha. Regras: so fora da agua, pontos positivos
     * e a integridade nunca passa de 100.
     */
    public boolean reparar(int pontos) {
        if (this.naAgua) {
            System.out.println("[REGRA] Nao da para reparar a prancha dentro da agua.");
            return false;
        }
        if (pontos <= 0) {
            System.out.println("[REGRA] Pontos de reparo invalidos: " + pontos + ".");
            return false;
        }
        this.integridade += pontos;
        if (this.integridade > 100) {
            this.integridade = 100; // limite maximo do estado
        }
        System.out.println("[OK] Reparo feito. Integridade: " + this.integridade + "%.");
        return true;
    }

    // ===== Metodo auxiliar =====
    public void exibirStatus() {
        System.out.println("Prancha " + modelo + " | " + tamanhoPes + " pes | " + quilhas + " quilhas | "
                + (parafinada ? "parafinada" : "sem parafina") + " | "
                + (naAgua ? "na agua" : "na areia") + " | integridade " + integridade + "%");
    }

    // ===== Getters =====
    public String getModelo() { return modelo; }
    public double getTamanhoPes() { return tamanhoPes; }
    public int getQuilhas() { return quilhas; }
    public boolean isParafinada() { return parafinada; }
    public boolean isNaAgua() { return naAgua; }
    public int getIntegridade() { return integridade; }
}
