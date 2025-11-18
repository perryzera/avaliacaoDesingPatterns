
public class ModuloAlertas implements Observer {

    @Override
    public void update(String sensorNome, double valor) {
        if (valor > 70) {
            System.out.println("[ALERTA] Valor alto detectado no sensor " + sensorNome + ": " + valor);
        }
    }
}
