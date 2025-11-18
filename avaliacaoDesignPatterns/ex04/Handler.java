
public abstract class Handler {

    protected Handler next; // próximo da cadeia

    public Handler setNext(Handler next) {
        this.next = next;
        return next;
    }

    public void verificar(Transaction t) {
        if (!executar(t)) {
            System.out.println("🚫 Transação barrada em: " + this.getClass().getSimpleName());
            return;
        }

        if (next != null) {
            next.verificar(t);
        } else {
            System.out.println("✅ Transação aprovada!");
        }
    }

    protected abstract boolean executar(Transaction t);
}
