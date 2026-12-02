package hw5;

public class ex2 {
	//請設計一個方法為randAvg(),從10個 0~100(含100)的整數
	//亂數中取平均值並印出這10個亂數與平均值,如圖:
//平均 : 10個數字相加 除10
	
	public void randAvg() {
		int sum = 0 ;
		
		for(int i = 0 ; i < 10; i++  ) {
			int r = (int)(Math.random()*101 );
			sum = sum + r;
			
			System.out.println(r);
					}
		double agv =  (double) sum/10;
		
		System.out.println("平均" + agv);
	}
	
	public static void main(String[] args) {
		
		ex2 obj = new ex2();
		obj.randAvg();
		
			
		}
	}

