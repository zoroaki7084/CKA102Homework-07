package hw5;

public class ex4MyRectangle {

	private double width;
	private double depth;

	public ex4MyRectangle() {

	}

	public ex4MyRectangle(double width, double depth) {
		this.width = width;
		this.depth = depth;

	}

	public void setWidth(double width) {
		this.width = width;
	}

	public void setDepth(double depth) {
		this.depth = depth;
	}

	public double getArea() {
		return width * depth;
	}

}
