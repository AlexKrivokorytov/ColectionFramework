import java.io.File;
import java.io.FileNotFoundException;
import java.util.Comparator;
import java.util.Scanner;
import java.util.TreeSet;

public class Task7SortedSet {
    public static void main(String[] args) {
        TreeSet<Item> set = new TreeSet<>(new Comparator<Item>() {
            @Override
            public int compare(Item o1, Item o2) {
                return o1.getName().compareTo(o2.getName());
            }
        });
        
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
        
        System.out.println("Sorted set output: " + set);
    }
}
