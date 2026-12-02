package hw5;

public class ex4MyRectangleMain {
	public static void main(String[] args) {

		ex4MyRectangle r1 = new ex4MyRectangle();

		r1.setWidth(10);
		r1.setDepth(20);

		System.out.println(r1.getArea());
		
		System.out.println("=============");
		
		ex4MyRectangle r2 = new ex4MyRectangle(10,20);
		
		System.out.println(r2.getArea());
	}
}