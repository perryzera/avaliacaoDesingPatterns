
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;

public class LoggerSingleton {

    private static volatile LoggerSingleton instance; // garante visibilidade entre threads
    private FileWriter writer;

    private LoggerSingleton() {
        try {
            writer = new FileWriter("logs.txt", true); // append
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static LoggerSingleton getInstance() {
        if (instance == null) {
            synchronized (LoggerSingleton.class) { // garante segurança em multi-thread
                if (instance == null) {
                    instance = new LoggerSingleton();
                }
            }
        }
        return instance;
    }

    public synchronized void log(String mensagem) {
        try {
            String texto = LocalDateTime.now() + " - " + mensagem + "\n";
            writer.write(texto);
            writer.flush();

            // simulação envio para servidor externo
            System.out.println("[Enviando ao servidor]: " + texto);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
