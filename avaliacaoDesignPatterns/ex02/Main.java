
public class Main {

    public static void main(String[] args) {

        CalculadoraRisco calculadora = new CalculadoraRisco(new ModeloConservador());

        double renda = 8000;
        double patrimonio = 150000;
        double idade = 35;
        double experiencia = 5;

        System.out.println("=== Modelo Conservador ===");
        System.out.println("Risco calculado: " + calculadora.calcular(renda, patrimonio, idade, experiencia));

        calculadora.setStrategy(new ModeloModerado());
        System.out.println("\n=== Modelo Moderado ===");
        System.out.println("Risco calculado: " + calculadora.calcular(renda, patrimonio, idade, experiencia));

        calculadora.setStrategy(new ModeloAgressivo());
        System.out.println("\n=== Modelo Agressivo ===");
        System.out.println("Risco calculado: " + calculadora.calcular(renda, patrimonio, idade, experiencia));
    }
}
