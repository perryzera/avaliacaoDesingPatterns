
public class ValorSuspeitoHandler extends Handler {

    @Override
    protected boolean executar(Transaction t) {
        System.out.println("Verificando valor suspeito...");
        return t.valor <= 5000; // limite fictício
    }
}
