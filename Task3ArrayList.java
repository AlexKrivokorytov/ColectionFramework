import java.util.*;

public class Task3ArrayList {
    public static void main(String[] args) {
        ArrayList<Car> list = new ArrayList<>(CsvReader.read("Auto.csv"));

        for (Car car : list) System.out.println(car);

        System.out.println("Index of first: " + list.indexOf(list.get(0)));
        System.out.println("Element at 1: " + list.get(1));
        System.out.println("Sublist: " + list.subList(1, 3));

        list.sort(Comparator.comparing(Car::getName));
        System.out.println("Sorted: " + list.subList(0, 5));

        list.add(new Car(30, 4, 120, 90, 2500, 15.0, 82, 1, "custom car"));
        list.remove(0);
        System.out.println("Final size: " + list.size());
    }
}
