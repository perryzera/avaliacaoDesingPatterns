
public class HistoricoHandler extends Handler {

    @Override
    protected boolean executar(Transaction t) {
        System.out.println("Verificando histórico do usuário...");
        return !t.historicoRuim;
    }
}
