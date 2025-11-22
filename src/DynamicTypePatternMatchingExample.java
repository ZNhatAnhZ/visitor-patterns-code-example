abstract sealed class Animal {
    public abstract boolean collides(Cat cat);
    public abstract boolean collides(Dog dog);
}

abstract non-sealed class ExtendedAnimal extends Animal {
    public abstract boolean collides(Chicken chicken);
}

final class Chicken extends ExtendedAnimal {
    @Override
    public boolean collides(Cat cat) {
        System.out.println("Chicken collides with a cat.");
        return false;
    }

    @Override
    public boolean collides(Dog dog) {
        System.out.println("Chicken collides with a dog.");
        return false;
    }

    @Override
    public boolean collides(Chicken chicken) {
        System.out.println("Chicken collides with another chicken.");
        return false;
    }
}

final class Cat extends Animal {

    @Override
    public boolean collides(Cat cat) {
        System.out.println("Cat collides with another cat.");
        return false;
    }

    @Override
    public boolean collides(Dog dog) {
        System.out.println("Cat collides with a dog.");
        return false;
    }
}

final class Dog extends Animal {
    @Override
    public boolean collides(Cat cat) {
        System.out.println("Dog collides with a cat.");
        return false;
    }

    @Override
    public boolean collides(Dog dog) {
        System.out.println("Dog collides with another dog.");
        return false;
    }
}

public class DynamicTypePatternMatchingExample {
    public static void main(String[] args) {
        Animal cat = new Cat();
        Animal dog = new Dog();
//        cat.collides(dog);
//        dog.collides(cat);
        boolean result = switch (dog) {
            case Cat c -> cat.collides(c);
            case Dog d -> cat.collides(d);
//            case Chicken c -> cat.collides(c);
            default -> throw new IllegalStateException("Unexpected value: " + dog); // using default here does not adhere to the pure FP pattern matching
            // the default here just to allow the code to compile
        };
    }
}
