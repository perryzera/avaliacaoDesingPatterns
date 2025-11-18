
public class Main {

    public static void main(String[] args) {

        // Montando a cadeia de responsabilidade
        Handler chain = new ValorSuspeitoHandler();
        chain.setNext(new GeoHandler())
                .setNext(new HistoricoHandler())
                .setNext(new DispositivoHandler());

        // Criando transações para teste
        Transaction t1 = new Transaction(3000, "Brasil", false, false);
        Transaction t2 = new Transaction(9000, "Brasil", false, false);
        Transaction t3 = new Transaction(1000, "Coreia do Norte", false, false);
        Transaction t4 = new Transaction(1000, "Brasil", true, false);
        Transaction t5 = new Transaction(1000, "Brasil", false, true);

        System.out.println("---- TESTE 1 ----");
        chain.verificar(t1);

        System.out.println("\n---- TESTE 2 ----");
        chain.verificar(t2);

        System.out.println("\n---- TESTE 3 ----");
        chain.verificar(t3);

        System.out.println("\n---- TESTE 4 ----");
        chain.verificar(t4);

        System.out.println("\n---- TESTE 5 ----");
        chain.verificar(t5);
    }
}
