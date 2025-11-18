
public class GeoHandler extends Handler {

    @Override
    protected boolean executar(Transaction t) {
        System.out.println("Verificando geolocalização...");
        return !t.paisOrigem.equalsIgnoreCase("Coreia do Norte");
    }
}
