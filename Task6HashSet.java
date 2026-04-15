import java.util.*;

public class Task6HashSet {
    public static void main(String[] args) {
        HashSet<Car> set = new HashSet<>(CsvReader.read("Auto.csv"));

        Car target = new Car(18, 8, 307, 130, 3504, 12.0, 70, 1, "chevrolet chevelle malibu");
        System.out.println("Contains chevrolet chevelle malibu: " + set.contains(target));

        set.add(new Car(30, 4, 120, 90, 2500, 15.0, 82, 1, "custom car"));
        set.remove(target);

        for (Car car : set) System.out.println(car);
        for (Car car : set) System.out.println("HashCode of " + car.getName() + ": " + car.hashCode());

        ArrayList<Car> list = new ArrayList<>(set);
        list.sort(Comparator.comparing(Car::getName));
        System.out.println("Sorted (first 5): " + list.subList(0, Math.min(5, list.size())));
    }
}
