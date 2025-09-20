 class Shape {
	public void findArea() {
		
	}
	public void printArea() {
		
	}
}
 class Triangle extends Shape {
	private double a;
	public void findArea() {
		a=6*9/2;
	}
	public void printArea() {
		System.out.println("Triangle's Area: "+a);
	}
}
 class Rectangle extends Shape {
	private double a;
	public void findArea() {
		a=9*8;
	}
	public void printArea() {
		System.out.println("Rectangle's Area: "+a);
	}
}
 class Circle extends Shape {
	private double a;
	public void findArea() {
		a=3.14*5*5;
	}
	public void printArea() {
		System.out.println("Circle's Area: "+a);
	}
}
public class ShapeApp {
	public static void main(String[] args) {
		Shape s;
		s=new Circle();
		s.findArea();
		s.printArea();
		s=new Rectangle();
		s.findArea();
		s.printArea();
		s=new Triangle();
		s.findArea();
		s.printArea();
	}
}
