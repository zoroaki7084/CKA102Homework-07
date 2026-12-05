package HomeWorkExt;

public class SwordMan extends Hero {
	
	public SwordMan() {
		super();
	}
	
	public SwordMan(String name, int level, double exp) {
		super(name, level, exp);
		setmoveBehavior(new RunMove());
		setdefendBehavior(new NormalDefend());
	}
	
	@Override
	public void attack() {
		System.out.println("揮劍");
	}
	

	
}
