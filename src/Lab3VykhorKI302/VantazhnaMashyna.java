package Lab3VykhorKI302;

import java.io.IOException;

public class VantazhnaMashyna extends Mashyna implements Zavantage {

    private double vantazh;
    private final double maxVaga = 5000;

    /**
     * Конструктор вантажної машини
     */
    public VantazhnaMashyna(String typ, int potuzhnist) throws IOException {
        super(typ, potuzhnist);
        this.vantazh = 0;
    }

    /**
     * Реалізація руху вантажної машини
     */
    @Override
    public void rukhatysya() throws IOException {
        log("Вантажна машина рухається з вантажем " + vantazh + " кг");
        System.out.println("Вантажна машина їде");
    }

    /**
     * Завантаження вантажу
     */
    @Override
    public void zavantazhyty(double vaga) {
        if (vaga + vantazh <= maxVaga) {
            vantazh += vaga;
            System.out.println("Завантажено " + vaga + " кг");
        } else {
            System.out.println("Перевищено максимальну вантажопідйомність");
        }
    }

    /**
     * Розвантаження машини
     */
    @Override
    public void rozvantazhyty() {
        vantazh = 0;
        System.out.println("Машину розвантажено");
    }
}
