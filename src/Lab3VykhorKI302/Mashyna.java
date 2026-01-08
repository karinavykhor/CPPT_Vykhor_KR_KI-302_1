package Lab3VykhorKI302;


import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;

/**
 * Абстрактний клас Mashyna.
 * Базовий клас для всіх типів машин.
 */
public abstract class Mashyna {

    protected String typ;
    protected int potuzhnist;
    protected FileWriter logFile;

    /**
     * Конструктор машини
     */
    public Mashyna(String typ, int potuzhnist) throws IOException {
        this.typ = typ;
        this.potuzhnist = potuzhnist;
        this.logFile = new FileWriter("log_lab3.txt", true);
        log("Створено машину типу: " + typ);
    }

    /**
     * Абстрактний метод руху
     */
    public abstract void rukhatysya() throws IOException;

    /**
     * Запуск машини
     */
    public void zapustyty() throws IOException {
        log("Машину запущено");
        System.out.println("Машина запущена");
    }

    /**
     * Запис у лог-файл
     */
    protected void log(String msg) throws IOException {
        logFile.write(LocalDateTime.now() + " — " + msg + "\n");
        logFile.flush();
    }

    /**
     * Закриття лог-файлу
     */
    public void closeLog() throws IOException {
        logFile.close();
    }
}
