package Lab6VykhorKI302;


public class DoublyLinkedList<T extends Comparable<T>> {

    private class Node {
        T data;
        Node prev;
        Node next;

        Node(T data) {
            this.data = data;
        }
    }

    private Node head;
    private Node tail;

    /**
     * Додавання елемента в кінець списку
     */
    public void addLast(T data) {
        Node node = new Node(data);
        if (head == null) {
            head = tail = node;
        } else {
            tail.next = node;
            node.prev = tail;
            tail = node;
        }
    }

    /**
     * Додавання елемента на початок списку
     */
    public void addFirst(T data) {
        Node node = new Node(data);
        if (head == null) {
            head = tail = node;
        } else {
            node.next = head;
            head.prev = node;
            head = node;
        }
    }

    /**
     * Виймання першого елемента списку
     */
    public T removeFirst() {
        if (head == null) return null;
        T data = head.data;
        head = head.next;
        if (head != null) head.prev = null;
        else tail = null;
        return data;
    }

    /**
     * Виймання останнього елемента списку
     */
    public T removeLast() {
        if (tail == null) return null;
        T data = tail.data;
        tail = tail.prev;
        if (tail != null) tail.next = null;
        else head = null;
        return data;
    }

    /**
     * Пошук максимального елемента (непарний варіант)
     *
     * @return максимальний елемент списку або null
     */
    public T findMax() {
        if (head == null) return null;
        T max = head.data;
        Node current = head.next;
        while (current != null) {
            if (current.data.compareTo(max) > 0) {
                max = current.data;
            }
            current = current.next;
        }
        return max;
    }

    /**
     * Виведення списку на екран
     */
    public void printList() {
        Node current = head;
        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }
}
