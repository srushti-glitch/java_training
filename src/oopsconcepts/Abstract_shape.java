package oopsconcepts;
abstract class Shape {
	    abstract void calculateArea();
	}

	class Circle extends Shape {
	    void calculateArea() {
	        double r = 5;
	        System.out.println("Circle Area = " + (3.14 * r * r));
	    }
	}

	class Rectangle extends Shape {
	    void calculateArea() {
	        int l = 4, b = 6;
	        System.out.println("Rectangle Area = " + (l * b));
	    }
	}

	public class Abstract_shape {
	    public static void main(String[] args) {
	        Shape s1 = new Circle();
	        Shape s2 = new Rectangle();

	        s1.calculateArea();
	        s2.calculateArea();
	    }
	}


