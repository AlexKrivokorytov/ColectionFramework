import java.util.*;

public class Task5ArrayDeque {
    public static void main(String[] args) {
        ArrayDeque<Car> deque = new ArrayDeque<>(CsvReader.read("Auto.csv"));

        System.out.println("First: " + deque.getFirst());
        System.out.println("Last: " + deque.getLast());

        deque.addFirst(new Car(25, 4, 110, 80, 2200, 14.5, 81, 2, "aaa car"));
        deque.addLast(new Car(30, 4, 120, 90, 2500, 15.0, 82, 1, "zzz car"));

        for (Car car : deque) System.out.println(car);

        System.out.println("Reverse order:");
        Iterator<Car> desc = deque.descendingIterator();
        while (desc.hasNext()) System.out.println(desc.next());

        try {
            while (true) {
                deque.removeFirst();
                if (deque.isEmpty()) deque.removeFirst();
            }
        } catch (NoSuchElementException e) {
            System.out.println("Queue is empty, caught exception");
        }

        Car carA = new Car(18, 8, 307, 130, 3504, 12.0, 70, 1, "chevrolet chevelle malibu");
        Car carB = new Car(15, 8, 350, 165, 3693, 11.5, 70, 1, "buick skylark 320");
        deque.add(carA); deque.add(carB); deque.add(carA);
        deque.removeFirstOccurrence(carA);
        deque.removeLastOccurrence(carB);
        System.out.println("Final: " + deque);
    }
}
