class Animal {

    // Method to eat
    public void eat() {
        System.out.println("Animal is eating.");
    }

    // Method to sleep
    public void sleep() {
        System.out.println("Animal is sleeping.");
    }
}

class Bird extends Animal {

    // Overriding eat() method
    @Override
    public void eat() {
        System.out.println("Bird is eating seeds.");
    }

    // Overriding sleep() method
    @Override
    public void sleep() {
        System.out.println("Bird is sleeping in the nest.");
    }

    // New method
    public void fly() {
        System.out.println("Bird is flying.");
    }
}

public class animal {
    public static void main(String[] args) {

        // Create Animal object
        Animal animal = new Animal();
        System.out.println("Animal Object:");
        animal.eat();
        animal.sleep();

        System.out.println();

        // Create Bird object
        Bird bird = new Bird();
        System.out.println("Bird Object:");
        bird.eat();
        bird.sleep();
        bird.fly();
    }
}

