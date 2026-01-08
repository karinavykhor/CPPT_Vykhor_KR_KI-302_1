package Lab3VykhorKI302;


/**
 * Головний клас програми
 */
public class Main {
    public static void main(String[] args) {
        try {
            VantazhnaMashyna vm = new VantazhnaMashyna("Дизельна", 400);
            vm.zapustyty();
            vm.zavantazhyty(2500);
            vm.rukhatysya();
            vm.rozvantazhyty();
            vm.closeLog();
        } catch (Exception e) {
            System.out.println("Помилка: " + e.getMessage());
        }
    }
}
