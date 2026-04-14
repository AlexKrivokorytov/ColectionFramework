import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class Task3ArrayList {
    public static void main(String[] args) {
        ArrayList<Item> list = new ArrayList<>();
        
        try (Scanner scanner = new Scanner(new File("data.txt"))) {
            while (scanner.hasNext()) {
                list.add(new Item(scanner.nextInt(), scanner.next()));
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }

        for (Item item : list) {
            System.out.println(item);
        }

        Item searchItem = new Item(3, "Cherry");
        System.out.println("Index of 3 Cherry: " + list.indexOf(searchItem));

        System.out.println("Element at index 1: " + list.get(1));

        List<Item> subList = list.subList(1, 3);
        System.out.println("Sublist: " + subList);

        list.sort(Comparator.comparing(Item::getName));
        System.out.println("Sorted: " + list);

        list.add(new Item(6, "Fig"));
        
        list.remove(0);
        list.remove(new Item(2, "Banana"));
        
        System.out.println("Final: " + list);
    }
}
