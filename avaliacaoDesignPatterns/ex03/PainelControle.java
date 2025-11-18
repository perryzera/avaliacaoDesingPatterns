
public class PainelControle implements Observer {

    @Override
    public void update(String sensorNome, double valor) {
        System.out.println("[Painel] Sensor " + sensorNome + " atualizado: " + valor);
    }
}
