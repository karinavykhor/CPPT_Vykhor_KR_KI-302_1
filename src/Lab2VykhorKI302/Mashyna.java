package Lab2VykhorKI302;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;


public class Mashyna {

    private Dvygun dvygun;
    private Kolesa kolesa;
    private Vodiy vodiy;
    private FileWriter logFile;

    /**
     * Конструктор за замовчуванням
     */
    public Mashyna() throws IOException {
        this.dvygun = new Dvygun("бензиновий", 120);
        this.kolesa = new Kolesa(16, "літні");
        this.vodiy = new Vodiy("Невідомий", 0);
        this.logFile = new FileWriter("log.txt", true);
        log("Створено машину за замовчуванням");
    }

    /**
     * Конструктор з параметрами
     */
    public Mashyna(Dvygun dvygun, Kolesa kolesa, Vodiy vodiy) throws IOException {
        this.dvygun = dvygun;
        this.kolesa = kolesa;
        this.vodiy = vodiy;
        this.logFile = new FileWriter("log.txt", true);
        log("Створено машину з параметрами");
    }

    /**
     * Запуск двигуна
     */
    public void zapustyty() throws IOException {
        log("Двигун запущено");
        System.out.println("Машина запущена.");
    }

    /**
     * Зупинка двигуна
     */
    public void zupynyty() throws IOException {
        log("Двигун зупинено");
        System.out.println("Машину зупинено.");
    }

    /**
     * Рух машини
     */
    public void rukhatysya() throws IOException {
        log("Машина почала рух");
        System.out.println("Машина їде...");
    }

    /**
     * Поворот вліво
     */
    public void povorotVlivo() throws IOException {
        log("Поворот вліво");
        System.out.println("Машина повертає вліво.");
    }

    /**
     * Поворот вправо
     */
    public void povorotVpravo() throws IOException {
        log("Поворот вправо");
        System.out.println("Машина повертає вправо.");
    }

    /**
     * Заправка машини
     */
    public void zapravka() throws IOException {
        log("Машину заправлено");
        System.out.println("Машину заправлено.");
    }

    /**
     * Заміна коліс
     */
    public void zaminaKolis() throws IOException {
        log("Колеса замінено");
        System.out.println("Колеса замінено.");
    }

    /**
     * Зміна водія
     */
    public void zminaVodiy(Vodiy noviyVodiy) throws IOException {
        this.vodiy = noviyVodiy;
        log("Змінено водія на: " + noviyVodiy.getImya());
        System.out.println("Новий водій: " + noviyVodiy.getImya());
    }

    /**
     * Виведення інформації про машину
     */
    public void info() throws IOException {
        String inf = "Машина: " + dvygun.getTyp()
                + ", потужність: " + dvygun.getPotuzhnist() + " к.с., "
                + "колеса: " + kolesa.getRozmir() + " дюймів, тип: " + kolesa.getTyp()
                + ", водій: " + vodiy.getImya();
        log("Виведено інформацію: " + inf);
        System.out.println(inf);
    }

    /**
     * Запис повідомлення у файл логів
     */
    private void log(String message) throws IOException {
        logFile.write(LocalDateTime.now() + " — " + message + "\n");
        logFile.flush();
    }

    /**
     * Закриття файлу логів
     */
    public void closeLog() {
        try {
            logFile.close();
            System.out.println("Файл логів закрито.");
        } catch (IOException e) {
            System.out.println("Помилка при закритті файлу логів.");
        }
    }

    /* ================== ВНУТРІШНІ КЛАСИ ================== */

    /**
     * Клас Dvygun описує двигун машини
     */
    public static class Dvygun {
        private String typ;
        private int potuzhnist;

        public Dvygun(String typ, int potuzhnist) {
            this.typ = typ;
            this.potuzhnist = potuzhnist;
        }

        public String getTyp() {
            return typ;
        }

        public int getPotuzhnist() {
            return potuzhnist;
        }
    }

    /**
     * Клас Kolesa описує колеса машини
     */
    public static class Kolesa {
        private int rozmir;
        private String typ;

        public Kolesa(int rozmir, String typ) {
            this.rozmir = rozmir;
            this.typ = typ;
        }

        public int getRozmir() {
            return rozmir;
        }

        public String getTyp() {
            return typ;
        }
    }

    /**
     * Клас Vodiy описує водія машини
     */
    public static class Vodiy {
        private String imya;
        private int dosvid;

        public Vodiy(String imya, int dosvid) {
            this.imya = imya;
            this.dosvid = dosvid;
        }

        public String getImya() {
            return imya;
        }

        public int getDosvid() {
            return dosvid;
        }
    }
}
