
public class CalculadoraRisco {

    private RiscoStrategy strategy;

    public CalculadoraRisco(RiscoStrategy strategy) {
        this.strategy = strategy;
    }

    public void setStrategy(RiscoStrategy strategy) {
        this.strategy = strategy;
    }

    public double calcular(double renda, double patrimonio, double idade, double experiencia) {
        return strategy.calcularRisco(renda, patrimonio, idade, experiencia);
    }
}
