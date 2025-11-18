
public class RelatorioSemanal extends Relatorio {

    @Override
    public void coletarDados() {
        System.out.println("[Semanal] Coletando dados dos últimos 7 dias...");
    }

    @Override
    public void gerarMetricas() {
        System.out.println("[Semanal] Gerando métricas ampliadas e comparativas...");
    }

    @Override
    public void formatar() {
        System.out.println("[Semanal] Formatando relatório com gráficos semanais.");
    }
}
