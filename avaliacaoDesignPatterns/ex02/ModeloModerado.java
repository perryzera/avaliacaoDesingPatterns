
public class ModeloModerado implements RiscoStrategy {

    @Override
    public double calcularRisco(double renda, double patrimonio, double idade, double experiencia) {
        return (patrimonio * 0.2) + (renda * 0.3) - (idade * 0.1) + (experiencia * 1.5);
    }
}
