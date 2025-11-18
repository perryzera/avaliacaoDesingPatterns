
public class RelatorioDiario extends Relatorio {

    @Override
    public void coletarDados() {
        System.out.println("[Diário] Coletando dados das últimas 24 horas...");
    }

    @Override
    public void gerarMetricas() {
        System.out.println("[Diário] Gerando métricas rápidas e de alta prioridade...");
    }

    @Override
    public void formatar() {
        System.out.println("[Diário] Formatando relatório em layout compacto.");
    }
}
