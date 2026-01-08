package Lab6VykhorKI302;


public class Main {

    public static void main(String[] args) {

        // Тестуємо з класом Student
        DoublyLinkedList<Student> students = new DoublyLinkedList<>();
        students.addLast(new Student("Каріна", 90));
        students.addLast(new Student("Олег", 75));
        students.addFirst(new Student("Віталік", 80));

        System.out.println("Список студентів:");
        students.printList();
        System.out.println("Максимальний елемент: " + students.findMax());

        System.out.println();

        // Тестуємо з класом Book
        DoublyLinkedList<Book> books = new DoublyLinkedList<>();
        books.addLast(new Book("Java", 500));
        books.addLast(new Book("Algorithms", 320));
        books.addFirst(new Book("OOP", 450));

        System.out.println("Список книг:");
        books.printList();
        System.out.println("Максимальний елемент: " + books.findMax());
    }
}
