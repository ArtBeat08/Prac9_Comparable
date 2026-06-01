import java.util.Comparator;

public class MyLinkedList implements Comparable<MyLinkedList> {

    private Node head;
    private Node tail;
    private int size;
    private int capacity;

    public MyLinkedList(int capacity) {

        if (capacity <= 0) {
            throw new InvalidCapacityException(
                    "Місткість повинна бути більше нуля");
        }

        this.capacity = capacity;
        head = null;
        tail = null;
        size = 0;
    }

    public void addFirst(int data) {

        if (data < 0) {
            throw new NegativeValueException(
                    "Від'ємні значення заборонені");
        }

        if (size >= capacity) {
            throw new ListOverflowException(
                    "Список переповнений");
        }

        Node newNode = new Node(data);

        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        }

        size++;
    }

    public void addLast(int data) {

        if (data < 0) {
            throw new NegativeValueException(
                    "Від'ємні значення заборонені");
        }

        if (size >= capacity) {
            throw new ListOverflowException(
                    "Список переповнений");
        }

        Node newNode = new Node(data);

        if (tail == null) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }

        size++;
    }

    public void add(int index, int data)
            throws InvalidIndexException {

        if (index < 0 || index > size) {
            throw new InvalidIndexException(
                    "Невірний індекс: " + index);
        }

        if (data < 0) {
            throw new NegativeValueException(
                    "Від'ємні значення заборонені");
        }

        if (size >= capacity) {
            throw new ListOverflowException(
                    "Список переповнений");
        }

        if (index == 0) {
            addFirst(data);
            return;
        }

        if (index == size) {
            addLast(data);
            return;
        }

        Node current = head;

        for (int i = 0; i < index; i++) {
            current = current.next;
        }

        Node newNode = new Node(data);

        newNode.next = current;
        newNode.prev = current.prev;

        current.prev.next = newNode;
        current.prev = newNode;

        size++;
    }

    public int get(int index)
            throws InvalidIndexException,
            EmptyListException {

        if (size == 0) {
            throw new EmptyListException(
                    "Список порожній");
        }

        if (index < 0 || index >= size) {
            throw new InvalidIndexException(
                    "Невірний індекс: " + index);
        }

        Node current = head;

        for (int i = 0; i < index; i++) {
            current = current.next;
        }

        return current.data;
    }

    public void remove(int index)
            throws InvalidIndexException,
            EmptyListException {

        if (size == 0) {
            throw new EmptyListException(
                    "Список порожній");
        }

        if (index < 0 || index >= size) {
            throw new InvalidIndexException(
                    "Невірний індекс: " + index);
        }

        if (size == 1) {
            head = null;
            tail = null;
            size = 0;
            return;
        }

        if (index == 0) {
            head = head.next;
            head.prev = null;
            size--;
            return;
        }

        if (index == size - 1) {
            tail = tail.prev;
            tail.next = null;
            size--;
            return;
        }

        Node current = head;

        for (int i = 0; i < index; i++) {
            current = current.next;
        }

        current.prev.next = current.next;
        current.next.prev = current.prev;

        size--;
    }

    public int size() {
        return size;
    }

    public int capacity() {
        return capacity;
    }

    public void clear() {
        head = null;
        tail = null;
        size = 0;
    }

    private void swap(Node a, Node b) {

        int temp = a.data;
        a.data = b.data;
        b.data = temp;
    }

    public void sort() {

        if (size < 2) {
            return;
        }

        boolean swapped;

        do {

            swapped = false;

            Node current = head;

            while (current.next != null) {

                if (current.data > current.next.data) {

                    swap(current, current.next);
                    swapped = true;
                }

                current = current.next;
            }

        } while (swapped);
    }

    public void sort(Comparator<Integer> comparator) {

        if (size < 2) {
            return;
        }

        boolean swapped;

        do {

            swapped = false;

            Node current = head;

            while (current.next != null) {

                if (comparator.compare(
                        current.data,
                        current.next.data) > 0) {

                    swap(current, current.next);
                    swapped = true;
                }

                current = current.next;
            }

        } while (swapped);
    }

    @Override
    public int compareTo(MyLinkedList other) {

        return this.size - other.size;
    }

    public void printList() {

        Node current = head;

        System.out.print("[");

        while (current != null) {

            System.out.print(current.data);

            if (current.next != null) {
                System.out.print(", ");
            }

            current = current.next;
        }

        System.out.println("]");
    }
}