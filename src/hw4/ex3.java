package hw4;

public class ex3 {

//	有個字串陣列如下 (八大行星):
//	{“mercury”, “venus”, “earth”, “mars”, “jupiter”, “saturn”, “uranus”, “neptune”}
//	請用程式計算出這陣列裡面共有多少個母音(a, e, i, o, u)
//	(提示:字元比對,String方法)
	
	public static void main (String[] args) {
		String[] s = { "mercury", "venus", "earth", "mars", "jupiter",
				"saturn", "uranus", "neptune"};
		
		int count = 0; 
		     // s.length 陣列長度  s[i].length() 字串長度
		  for (int i = 0 ; i < s.length ; i++) {
			  for (int j = 0 ; j < s[i].length() ; j++) {
				  
				  char m = s[i].charAt(j);
				  
				  if ( m == 'a'||m == 'e' || m ==  'i' || m ==  'o' 
						  || m ==  'u' ){
					  
					   count++ ;
			
				  }	  
			  }
		  }
		
		System.out.println(count);
		
		
		}
		
	
	
	
	
}
