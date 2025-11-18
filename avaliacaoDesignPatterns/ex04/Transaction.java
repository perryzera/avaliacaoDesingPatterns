
public class Transaction {

    public double valor;
    public String paisOrigem;
    public boolean historicoRuim;
    public boolean dispositivoDesconhecido;

    public Transaction(double valor, String paisOrigem, boolean historicoRuim, boolean dispositivoDesconhecido) {
        this.valor = valor;
        this.paisOrigem = paisOrigem;
        this.historicoRuim = historicoRuim;
        this.dispositivoDesconhecido = dispositivoDesconhecido;
    }
}
