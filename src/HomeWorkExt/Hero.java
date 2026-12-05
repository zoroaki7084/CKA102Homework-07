package HomeWorkExt;

public abstract class Hero {
	// 省略 getter/setter...
	
	private String name;
	private int level;
	private double exp;
	private MoveBehavior moveBehavior;
	private DefendBehavior defendBehavior;
	
	public Hero() {
		this("David", 1, 0);
	}
	
	public Hero(String name, int level, double exp) {
		this.name = name;
		this.level = level;
		this.exp = exp;
	}
	
	public abstract void attack();
	
	public void move() {
		moveBehavior.move();
	}
	
	public void setmoveBehavior(MoveBehavior moveBehavior) {
		this.moveBehavior = moveBehavior;
	}
	
	public void defend() {
		defendBehavior.defend();
	}
	
	public void setdefendBehavior(DefendBehavior defendBehavior) {
		this.defendBehavior = defendBehavior;
	}
}
