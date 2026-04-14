import java.io.File;
import java.io.FileNotFoundException;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;

public class Task4LinkedList {
    public static void main(String[] args) {
        LinkedList<Item> list = new LinkedList<>();
        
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
        
        for (int i = list.size() - 1; i >= 0; i--) {
            System.out.println(list.get(i));
        }

        System.out.println("First: " + list.getFirst());
        System.out.println("Last: " + list.getLast());

        System.out.println("Index of 3 Cherry: " + list.indexOf(new Item(3, "Cherry")));

        System.out.println("Element at 1: " + list.get(1));

        List<Item> subList = list.subList(1, 3);
        System.out.println("Sublist: " + subList);

        list.sort(Comparator.comparing(Item::getName));
        System.out.println("Sorted: " + list);

        list.addFirst(new Item(0, "Apricot"));
        list.addLast(new Item(6, "Fig"));

        list.remove(0);
        list.remove(new Item(3, "Cherry"));
        
        System.out.println("Final: " + list);
    }
}
