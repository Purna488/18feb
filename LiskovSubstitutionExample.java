
abstract class Shape {
    abstract int getArea();
}


class Rectangle extends Shape {

    protected int width;
    protected int height;

    public Rectangle(int width, int height) {
        this.width = width;
        this.height = height;
    }

    
    int getArea() {
        return width * height;
    }
}


class Square extends Shape {

    private int side;

    public Square(int side) {
        this.side = side;
    }

    @Override
    int getArea() {
        return side * side;
    }
}


class AreaPrinter {

    public static void printArea(Shape shape) {
        System.out.println("Area: " + shape.getArea());
    }
}

public class LiskovSubstitutionExample {

    public static void main(String[] args) {

        Shape rectangle = new Rectangle(10, 5);
        Shape square = new Square(4);

        AreaPrinter.printArea(rectangle);
        AreaPrinter.printArea(square);
    }
}
