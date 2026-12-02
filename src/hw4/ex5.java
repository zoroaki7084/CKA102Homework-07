package hw4;

import java.util.Scanner;

public class ex5 {

//	請設計由鍵盤輸入三個整數,分別代表西元yyyy年,mm月,dd日,執行後會顯示是該年的第幾天
//
//	例:輸入 1984 9 8 三個號碼後,程式會顯示「輸入的日期為該年第252天」
//
//	(提示1:Scanner,陣列)
//	(提示2:需將閏年條件加入)
//	(提示3:擋下錯誤輸入:例如月份輸入為2,則日期不該超過29)
	
	public static void main (String [] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("請輸入三個數字,分別代表西元yyyy年,mm月,dd日");
		int a = sc.nextInt();  //年   閏年計算 年份能被4整除
		int b = sc.nextInt();  //月
		int c = sc.nextInt();  //日
		//建立月份陣列
		
		int [] days = {31,28,31,30,31,30,31,31,30,31,30,31};
		//判斷閏月
		
		if ((a % 4 == 0 && a % 100 != 0)|| a % 400 == 0   ) {
			days [1]  = 29 ;
		}
		
		//檢查日期
		if (b < 1 || b > 12) {
			System.out.println("月份輸入錯誤");
		}else if (c < 1 ||c > days[b - 1]) {
			System.out.println("日期輸入錯誤");
		    }else {
		    	
		int total = 0;
		
		for (int i = 0 ;  i < b - 1 ; i++ ) {
		    total += days[i];	
		}
		total = total + c;
		System.out.println("輸入的日期為該年第" + total + "天");
		    }
	}
}
