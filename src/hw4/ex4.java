package hw4;

import java.util.Scanner;

public class ex4 {

//	阿文上班時忘了帶錢包,想要向同事借錢,和他交情比較好的同事共有 5 個,其員工編號與身上現金列
//	表如下:員工編號 25   32    8    19     27
//      身上現金 3500  800  500  1000   1200
//	請設計一個程式,可以讓小華輸入欲借的金額後,便會顯示哪些員工編號的同事
//	有錢可借他;並且統計有錢可借的總人數:例如輸入 1000 就顯示「有錢可借的
//	員工編號: 25 19 27 共 3 人!」
//
//	(提示:Scanner,二維陣列)
	
	public static void main (String [] args) {
		//第一步先將員工編號和身上現金作陣列設計出來
		int[][] employee ={ {25, 32, 8, 19, 27},
				{3500, 800, 500, 1000, 1200}};
		
		//第二步用Scanner 輸入想借的金額
		
		Scanner sc = new Scanner(System.in);
		System.out.println("請輸入你想借的金額");
		int money = sc.nextInt();
		//for迴圈 陣列裡有無相符的員工 印出來
		int count = 0; 
		
		for (int i = 0 ; i <employee[0].length ; i++ ) {
		if (employee[1][i] >=  money) {
			System.out.println(employee[0][i] + " ");
			count++;
		  }

		}
		System.out.println("共 " + count + " 人！");
	}
		
	
	
	
	
	
	
}
