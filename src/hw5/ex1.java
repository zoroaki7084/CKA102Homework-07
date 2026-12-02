package hw5;

import java.util.Scanner;

public class ex1 {
	//請設計一個方法為starSquare(int width, int height),
	//當使用者鍵盤輸入寬與高時,即會印出對應的*長方形,如圖
	
	public void starSquare(int width, int height) {
		for (int i = 0 ; i < height ; i++ ) {
			for (int j = 0 ; j < width; j++) {
				System.out.print("*");
			}
			System.out.println();
		}
	}
	
	public static void main (String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("請輸入寬");
		int w = sc.nextInt();
		
		System.out.println("請輸入高");
		int h = sc.nextInt();
		
		ex1 obj = new ex1();
		obj.starSquare(w, h);
		
	}
	
	

}
