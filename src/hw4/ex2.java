package hw4;

public class ex2 {
	
//	請建立一個字串,經過程式執行後,輸入結果是反過來的
//	例如String s = “Hello World”,執行結果即為dlroW olleH
//	(提示:String方法,陣列)

	public static void main (String[] args) {
		
	 String s ="Hello World";
	 char[] args2 = s.toCharArray();
	 int i = 0;
	 //i =args2.length (字元長度)   所以i= 11  
	 //又因為索引從0開始 所以11..11-1..10-1..以此類推到0
	   for (i = args2.length - 1 ; i >= 0 ; i-- ) {
		   System.out.print(args2[i]);
		   
	   }
			 
	 
	}
	
	
	

}
