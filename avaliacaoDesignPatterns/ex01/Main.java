
public class Main {

    public static void main(String[] args) {

        System.out.println("Gerando relatório diário:");
        CriadorRelatorio criadorDiario = new CriadorRelatorioDiario();
        criadorDiario.processar();

        System.out.println("Gerando relatório semanal:");
        CriadorRelatorio criadorSemanal = new CriadorRelatorioSemanal();
        criadorSemanal.processar();
    }
}
