
public class ModuloHistorico implements Observer {

    @Override
    public void update(String sensorNome, double valor) {
        System.out.println("[Histórico] Registrando valor do sensor " + sensorNome + ": " + valor);
    }
}
