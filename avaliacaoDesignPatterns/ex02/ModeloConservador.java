
public class ModeloConservador implements RiscoStrategy {

    @Override
    public double calcularRisco(double renda, double patrimonio, double idade, double experiencia) {
        return (patrimonio * 0.1) + (renda * 0.2) - (idade * 0.3) + (experiencia * 1);
    }
}
