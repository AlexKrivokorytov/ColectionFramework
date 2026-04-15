import java.util.*;

public class Task7SortedSet {
    public static void main(String[] args) {
        TreeSet<Car> set = new TreeSet<>(Comparator.comparing(Car::getName));
        set.addAll(CsvReader.read("Auto.csv"));

        Car target = new Car(18, 8, 307, 130, 3504, 12.0, 70, 1, "chevrolet chevelle malibu");
        System.out.println("Contains chevrolet chevelle malibu: " + set.contains(target));

        set.add(new Car(30, 4, 120, 90, 2500, 15.0, 82, 1, "custom car"));
        set.remove(target);

        for (Car car : set) System.out.println(car);

        System.out.println("First: " + set.first());
        System.out.println("Last: " + set.last());
        System.out.println("Size: " + set.size());
    }
}
