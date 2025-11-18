
public abstract class CriadorRelatorio {

    public abstract Relatorio criarRelatorio();

    public void processar() {
        Relatorio relatorio = criarRelatorio();
        relatorio.prepararRelatorio();
    }
}
