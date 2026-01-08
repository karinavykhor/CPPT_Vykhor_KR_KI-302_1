package Lab6VykhorKI302;


public class Book implements Comparable<Book> {

    private String title;
    private int pages;

    public Book(String title, int pages) {
        this.title = title;
        this.pages = pages;
    }

    public int compareTo(Book other) {
        return Integer.compare(this.pages, other.pages);
    }

    
    public String toString() {
        return title + " " + pages;
    }
}
