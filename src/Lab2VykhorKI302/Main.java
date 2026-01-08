package Lab2VykhorKI302;

public class Main {
    public static void main(String[] args) {
        try {
            Mashyna m = new Mashyna();
            m.info();
            m.zapustyty();
            m.rukhatysya();
            m.povorotVpravo();
            m.zupynyty();
            m.zapravka();
            m.zaminaKolis();
            m.zminaVodiy(new Mashyna.Vodiy("Каріна", 5));
            m.info();
            m.closeLog();
        } catch (Exception e) {
            System.out.println("Помилка: " + e.getMessage());
        }
    }
}
