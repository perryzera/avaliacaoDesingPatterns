
import java.util.ArrayList;
import java.util.List;

public class Sensor {

    private String nome;
    private double valor;
    private List<Observer> observers = new ArrayList<>();

    public Sensor(String nome) {
        this.nome = nome;
    }

    public void addObserver(Observer o) {
        observers.add(o);
    }

    public void removeObserver(Observer o) {
        observers.remove(o);
    }

    public void setValor(double novoValor) {
        this.valor = novoValor;
        notifyObservers();
    }

    public double getValor() {
        return valor;
    }

    public String getNome() {
        return nome;
    }

    private void notifyObservers() {
        for (Observer o : observers) {
            o.update(this.nome, this.valor);
        }
    }
}
