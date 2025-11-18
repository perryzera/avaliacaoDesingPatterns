
public class ModeloAgressivo implements RiscoStrategy {

    @Override
    public double calcularRisco(double renda, double patrimonio, double idade, double experiencia) {
        return (patrimonio * 0.3) + (renda * 0.5) - (idade * 0.2) + (experiencia * 2);
    }
}
