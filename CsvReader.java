import java.io.*;
import java.util.*;

class CsvReader {
    public static List<Car> read(String filePath) {
        List<Car> cars = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line = br.readLine();
            while ((line = br.readLine()) != null) {
                String[] p = line.split(",");
                if (p.length < 9) continue;
                cars.add(new Car(
                    Integer.parseInt(p[0].trim()), Integer.parseInt(p[1].trim()),
                    Integer.parseInt(p[2].trim()), Integer.parseInt(p[3].trim()),
                    Integer.parseInt(p[4].trim()), Double.parseDouble(p[5].trim()),
                    Integer.parseInt(p[6].trim()), Integer.parseInt(p[7].trim()),
                    p[8].trim().replaceAll("^\"|\"$", "")
                ));
            }
        } catch (IOException e) { e.printStackTrace(); }
        return cars;
    }
}
