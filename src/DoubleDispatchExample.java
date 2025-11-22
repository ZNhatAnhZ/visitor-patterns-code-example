abstract class Shape {
    public abstract boolean collides(Shape other);

    public abstract boolean collidesSquare(Square other);

    public abstract boolean collidesCircle(Circle other);
}

// Square.java
class Square extends Shape {
    @Override
    public boolean collides(Shape other) {
        // This uses the "double dispatch" pattern to call the appropriate collision method on the 'other' shape
        return other.collidesSquare(this);
    }

    @Override
    public boolean collidesSquare(Square other) {
        // Implementation for two squares collision
        System.out.println("Handling collision between two squares.");
        // Return true if collision occurs, false otherwise
        return false;
    }

    @Override
    public boolean collidesCircle(Circle other) {
        // Implementation for a square and a circle collision
        System.out.println("Handling collision between a square and a circle.");
        // Return true if collision occurs, false otherwise
        return false;
    }
}

// Circle.java
class Circle extends Shape {
    @Override
    public boolean collides(Shape other) {
        // This uses the "double dispatch" pattern to call the appropriate collision method on the 'other' shape
        return other.collidesCircle(this);
    }

    @Override
    public boolean collidesSquare(Square other) {
        // Implementation for a circle and a square collision
        System.out.println("Handling collision between a circle and a square.");
        // Return true if collision occurs, false otherwise
        return false;
    }

    @Override
    public boolean collidesCircle(Circle other) {
        // Implementation for two circles collision
        System.out.println("Handling collision between two circles.");
        // Return true if collision occurs, false otherwise
        return false;
    }
}

public class DoubleDispatchExample {
    public static void main(String[] args) {
        Shape s1 = new Square();
        Shape s2 = new Circle();
        Shape s3 = new Square();
        Shape s4 = new Circle();

        // Calling s1.collides(s2)
        // 1. s1 (Square) calls s2.collidesSquare(s1)
        // 2. s2 (Circle) calls its implementation of collidesSquare
        System.out.print("s1 (Square) collides with s2 (Circle): ");
        s1.collides(s2); // Outputs: Handling collision between a circle and a square.

        System.out.println();

        // Calling s2.collides(s1)
        // 1. s2 (Circle) calls s1.collidesCircle(s2)
        // 2. s1 (Square) calls its implementation of collidesCircle
        System.out.print("s2 (Circle) collides with s1 (Square): ");
        s2.collides(s1); // Outputs: Handling collision between a square and a circle.

        System.out.println();

        // Calling s1.collides(s3)
        // 1. s1 (Square) calls s3.collidesSquare(s1)
        // 2. s3 (Square) calls its implementation of collidesSquare
        System.out.print("s1 (Square) collides with s3 (Square): ");
        s1.collides(s3); // Outputs: Handling collision between two squares.

        System.out.println();

        // Calling s2.collides(s4)
        // 1. s2 (Circle) calls s4.collidesCircle(s2)
        // 2. s4 (Circle) calls its implementation of collidesCircle
        System.out.print("s2 (Circle) collides with s4 (Circle): ");
        s2.collides(s4); // Outputs: Handling collision between two circles.
    }
}


