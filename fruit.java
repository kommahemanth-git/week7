// Base class
class Fruit {
    protected String name;
    protected String taste;
    protected String size;

    // Constructor
    public Fruit(String name, String taste, String size) {
        this.name = name;
        this.taste = taste;
        this.size = size;
    }

    // Method
    public void eat() {
        System.out.println(name + " tastes " + taste + ".");
    }
}

// Derived class Apple
class Apple extends Fruit {

    public Apple(String size) {
        super("Apple", "Sweet", size);
    }

    @Override
    public void eat() {
        System.out.println(name + " tastes " + taste + ".");
    }
}

// Derived class Orange
class Orange extends Fruit {

    public Orange(String size) {
        super("Orange", "Sour", size);
    }

    @Override
    public void eat() {
        System.out.println(name + " tastes " + taste + ".");
    }
}

// Main class
public class fruit{
    public static void main(String[] args) {

        Apple apple = new Apple("Medium");
        Orange orange = new Orange("Large");

        apple.eat();
        orange.eat();
    }
}
