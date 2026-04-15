import java.util.Objects;

class Car implements Comparable<Car> {
    private int mpg, cylinders, displacement, horsepower, weight, year, origin;
    private double acceleration;
    private String name;

    public Car(int mpg, int cylinders, int displacement, int horsepower,
               int weight, double acceleration, int year, int origin, String name) {
        this.mpg = mpg; this.cylinders = cylinders; this.displacement = displacement;
        this.horsepower = horsepower; this.weight = weight; this.acceleration = acceleration;
        this.year = year; this.origin = origin; this.name = name;
    }

    public int getMpg() { return mpg; }
    public String getName() { return name; }
    public int getYear() { return year; }
    public int getCylinders() { return cylinders; }

    @Override
    public String toString() { return mpg + " " + cylinders + " " + name; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Car car = (Car) o;
        return mpg == car.mpg && cylinders == car.cylinders && Objects.equals(name, car.name);
    }

    @Override
    public int hashCode() { return Objects.hash(mpg, cylinders, name); }

    @Override
    public int compareTo(Car o) { return this.name.compareTo(o.name); }
}
