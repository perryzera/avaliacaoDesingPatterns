
public class Main {

    public static void main(String[] args) {
        Sensor temp = new Sensor("Temperatura");
        Sensor umid = new Sensor("Umidade");
        Sensor polu = new Sensor("Poluição");

        PainelControle painel = new PainelControle();
        ModuloAlertas alertas = new ModuloAlertas();
        ModuloHistorico historico = new ModuloHistorico();

        temp.addObserver(painel);
        temp.addObserver(alertas);
        temp.addObserver(historico);

        umid.addObserver(painel);
        umid.addObserver(historico);

        polu.addObserver(painel);
        polu.addObserver(alertas);
        polu.addObserver(historico);

        System.out.println("\n--- Atualização 1 ---");
        temp.setValor(32);
        umid.setValor(55);
        polu.setValor(80);

        System.out.println("\n--- Atualização 2 ---");
        temp.setValor(75);
        polu.setValor(40);
    }
}
