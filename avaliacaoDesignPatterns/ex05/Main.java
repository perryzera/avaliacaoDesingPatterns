
public class Main {

    public static void main(String[] args) {

        Runnable tarefa = () -> {
            LoggerSingleton logger = LoggerSingleton.getInstance();
            logger.log("Thread " + Thread.currentThread().getName() + " registrou um evento.");
        };
        
        for (int i = 0; i < 5; i++) {
            new Thread(tarefa, "T" + i).start();
        }

        LoggerSingleton logger = LoggerSingleton.getInstance();
        logger.log("Log do processo principal.");
    }
}
