import java.util.Scanner;

public class PseudoLinkedList {
    private String[] data;
    private int size;

    public PseudoLinkedList() {
        data = new String[10];
        size = 0;
    }

    public void add(String value) {
        ensureCapacity();
        data[size++] = value;
        System.out.println("Added: " + value);
    }

    public String poll() {
        if (size == 0) {
            System.out.println("List is empty.");
            return null;
        }
        String first = data[0];
        for (int i = 1; i < size; i++) {
            data[i - 1] = data[i];
        }
        size--;
        return first;
    }

    public String peek() {
        if (size == 0) {
            System.out.println("List is empty.");
            return null;
        }
        return data[0];
    }

    public String pop() {
        if (size == 0) {
            System.out.println("List is empty.");
            return null;
        }
        String last = data[size - 1];
        size--;
        return last;
    }

    private void ensureCapacity() {
        if (size == data.length) {
            String[] newData = new String[data.length * 2];
            for (int i = 0; i < data.length; i++) {
                newData[i] = data[i];
            }
            data = newData;
        }
    }

    public void printList() {
        if (size == 0) {
            System.out.println("List is empty.");
            return;
        }
        System.out.println("Current list:");
        for (int i = 0; i < size; i++) {
            System.out.println((i + 1) + ". " + data[i]);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        PseudoLinkedList list = new PseudoLinkedList();

        while (true) {
            System.out.println("\nMenu:");
            System.out.println("1. Add");
            System.out.println("2. Poll (Remove first)");
            System.out.println("3. Peek (View first)");
            System.out.println("4. Pop (Remove last)");
            System.out.println("5. View list");
            System.out.println("6. Exit");
            System.out.print("Choose option: ");

            int option = scanner.nextInt();
            scanner.nextLine();

            switch (option) {
                case 1:
                    System.out.print("Enter value to add: ");
                    String value = scanner.nextLine();
                    list.add(value);
                    break;
                case 2:
                    String polled = list.poll();
                    if (polled != null) {
                        System.out.println("Polled: " + polled);
                    }
                    break;
                case 3:
                    String peeked = list.peek();
                    if (peeked != null) {
                        System.out.println("Peek: " + peeked);
                    }
                    break;
                case 4:
                    String popped = list.pop();
                    if (popped != null) {
                        System.out.println("Popped: " + popped);
                    }
                    break;
                case 5:
                    list.printList();
                    break;
                case 6:
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}

