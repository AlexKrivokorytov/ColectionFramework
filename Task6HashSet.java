import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Scanner;

public class Task6HashSet {
    public static void main(String[] args) {
        HashSet<Item> set = new HashSet<>();
        
        try (Scanner scanner = new Scanner(new File("data.txt"))) {
            while (scanner.hasNext()) {
                set.add(new Item(scanner.nextInt(), scanner.next()));
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }

        System.out.println("Contains 1 Apple: " + set.contains(new Item(1, "Apple")));

        set.add(new Item(6, "Fig"));
        set.remove(new Item(1, "Apple"));

        for (Item item : set) {
            System.out.println(item);
        }

        for (Item item : set) {
            System.out.println("HashCode of " + item.getName() + ": " + item.hashCode());
        }

        Item[] array = set.toArray(new Item[0]);
        
        ArrayList<Item> list = new ArrayList<>(set);
        list.sort(Comparator.comparing(Item::getName));
        System.out.println("Sorted list from set: " + list);
    }
}
