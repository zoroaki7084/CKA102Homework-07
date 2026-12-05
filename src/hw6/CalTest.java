package hw6;

import java.util.Scanner;

public class CalTest {
	
	public static void main (String[] args) {
		
		Scanner sc = new Scanner(System.in);
		Calculator cal = new Calculator();
		System.out.println("請輸入x值");
		int x = sc.nextInt();
		
		System.out.println("請輸入y值");
		int y = sc.nextInt();
	
		
		try {  double r = cal.powerXY(x, y);
				System.out.println("運算結果" + r);
				
		}catch(CalException e) {
			System.out.println(e.getMessage());
			
		}
		
		sc.close();
	}

}
