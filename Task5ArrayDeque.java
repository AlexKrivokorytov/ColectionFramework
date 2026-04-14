import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class Task5ArrayDeque {
    public static void main(String[] args) {
        ArrayDeque<Item> deque = new ArrayDeque<>();
        
        try (Scanner scanner = new Scanner(new File("data.txt"))) {
            while (scanner.hasNext()) {
                deque.add(new Item(scanner.nextInt(), scanner.next()));
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }

        System.out.println("First: " + deque.getFirst());
        System.out.println("Last: " + deque.getLast());

        deque.addFirst(new Item(0, "Apricot"));
        deque.addLast(new Item(6, "Fig"));

        for (Item item : deque) {
            System.out.println(item);
        }
        
        System.out.println("Reverse order:");
        Iterator<Item> desc = deque.descendingIterator();
        while (desc.hasNext()) {
            System.out.println(desc.next());
        }

        try {
            while (true) {
                deque.removeFirst();
                if (deque.isEmpty()) {
                    deque.removeFirst();
                }
            }
        } catch (NoSuchElementException e) {
            System.out.println("Queue is empty, caught exception");
        }

        deque.add(new Item(1, "Apple"));
        deque.add(new Item(2, "Banana"));
        deque.add(new Item(1, "Apple"));

        deque.removeFirstOccurrence(new Item(1, "Apple"));
        deque.removeLastOccurrence(new Item(2, "Banana"));
        
        System.out.println("Final: " + deque);
    }
}
