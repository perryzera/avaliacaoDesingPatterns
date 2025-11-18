
public abstract class Relatorio {

    public abstract void coletarDados();

    public abstract void gerarMetricas();

    public abstract void formatar();

    public void prepararRelatorio() {
        coletarDados();
        gerarMetricas();
        formatar();
        System.out.println("Relatório gerado com sucesso!\n");
    }
}
