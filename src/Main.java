/**
 * Classe de teste: instancia os objetos e chama os metodos
 * com valores validos e invalidos para provar que as regras de negocio
 * protegem o estado dos objetos.
 */
public class Main {

    public static void main(String[] args) {

        // ==========================================================
        // OBJETO 1 - CANECA
        // ==========================================================
        System.out.println("=========== TESTE 1: CANECA ===========");
        Caneca caneca = new Caneca("Termica FIAP", "Preta", 350);
        caneca.exibirStatus();

        System.out.println("\n--- Valores validos ---");
        caneca.encher(200);     // ok
        caneca.beber(50);       // ok (e suja a caneca)
        caneca.exibirStatus();

        System.out.println("\n--- Valores invalidos ---");
        caneca.encher(500);     // bloqueado: passa da capacidade
        caneca.encher(-100);    // bloqueado: valor negativo
        caneca.beber(999);      // bloqueado: nao tem esse tanto
        caneca.lavar();         // bloqueado: ainda tem liquido dentro
        caneca.exibirStatus();

        System.out.println("\n--- Fluxo completo ---");
        caneca.beber(150);      // esvazia
        caneca.encher(100);     // bloqueado: caneca suja
        caneca.lavar();         // ok
        caneca.encher(300);     // ok
        caneca.exibirStatus();

        // ==========================================================
        // OBJETO 2 - PRANCHA DE SURF
        // ==========================================================
        System.out.println("\n\n=========== TESTE 2: PRANCHA DE SURF ===========");
        PranchaDeSurf prancha = new PranchaDeSurf("Fish Rip Curl", 6.2, 3);
        prancha.exibirStatus();

        System.out.println("\n--- Valores invalidos ---");
        prancha.entrarNaAgua();     // bloqueado: sem parafina
        prancha.pegarOnda(2.0);     // bloqueado: nao esta na agua
        prancha.reparar(-10);       // bloqueado: pontos negativos

        System.out.println("\n--- Valores validos ---");
        prancha.passarParafina();   // ok
        prancha.entrarNaAgua();     // ok
        prancha.pegarOnda(2.5);     // ok
        prancha.pegarOnda(1.5);     // ok
        prancha.exibirStatus();

        System.out.println("\n--- Regras dentro da agua ---");
        prancha.passarParafina();   // bloqueado: esta na agua
        prancha.pegarOnda(15);      // bloqueado: onda fora do intervalo
        prancha.reparar(20);        // bloqueado: esta na agua

        System.out.println("\n--- Sessao pesada e reparo ---");
        prancha.pegarOnda(8);
        prancha.pegarOnda(8);
        prancha.pegarOnda(8);       // integridade cai bastante
        prancha.sairDaAgua();       // ok
        prancha.entrarNaAgua();     // bloqueado: sem parafina + integridade baixa
        prancha.reparar(60);        // ok (nunca passa de 100)
        prancha.passarParafina();   // ok
        prancha.entrarNaAgua();     // ok
        prancha.exibirStatus();

        // Objeto criado com dados invalidos: o construtor corrige o estado
        System.out.println("\n--- Construtor protegendo o estado ---");
        PranchaDeSurf pranchaInvalida = new PranchaDeSurf("Teste", 20.0, 9);
        pranchaInvalida.exibirStatus();
    }
}
