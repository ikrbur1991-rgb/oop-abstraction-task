public class Main {
    public static void main(String[] args) {
        System.out.println("=== A SXEMA: Abstract GeometricFigure ===");
        GeometricFigure triangle = new Triangle(3.0, 4.0, 5.0);
        GeometricFigure trapezium = new Trapezium(6.0, 10.0, 4.0);
        GeometricFigure rectangle = new Rectangle(5.0, 8.0);

        System.out.println("Triangle -> Yuza: " + triangle.area() + ", Perimetr: " + triangle.perimeter());
        System.out.println("Trapezium -> Yuza: " + trapezium.area() + ", Perimetr: " + trapezium.perimeter());
        System.out.println("Rectangle -> Yuza: " + rectangle.area() + ", Perimetr: " + rectangle.perimeter());

        System.out.println("\n=== B SXEMA: Abstract Animal ===");
        Animal dog = new Dog("Rex");
        Animal duck = new Duck("Donald");
        Animal cat = new Cat("Whiskers");

        System.out.println(dog.getName() + " -> " + dog.sound());
        System.out.println(duck.getName() + " -> " + duck.sound());
        System.out.println(cat.getName() + " -> " + cat.sound());
    }
}
