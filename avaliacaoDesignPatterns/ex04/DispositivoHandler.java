
public class DispositivoHandler extends Handler {

    @Override
    protected boolean executar(Transaction t) {
        System.out.println("Verificando dispositivo...");
        return !t.dispositivoDesconhecido;
    }
}
