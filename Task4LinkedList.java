import java.util.*;

public class Task4LinkedList {
    public static void main(String[] args) {
        LinkedList<Car> list = new LinkedList<>(CsvReader.read("Auto.csv"));

        for (Car car : list) System.out.println(car);
        for (int i = list.size() - 1; i >= 0; i--) System.out.println(list.get(i));

        System.out.println("First: " + list.getFirst());
        System.out.println("Last: " + list.getLast());
        System.out.println("Index of first: " + list.indexOf(list.getFirst()));
        System.out.println("Element at 1: " + list.get(1));
        System.out.println("Sublist: " + list.subList(1, 3));

        list.sort(Comparator.comparing(Car::getName));
        System.out.println("Sorted: " + list.subList(0, 3));

        list.addFirst(new Car(25, 4, 110, 80, 2200, 14.5, 81, 2, "aaa car"));
        list.addLast(new Car(30, 4, 120, 90, 2500, 15.0, 82, 1, "zzz car"));
        list.remove(0);
        list.remove(list.getFirst());
        System.out.println("Final size: " + list.size());
    }
}
