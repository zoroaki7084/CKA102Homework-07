package hw6;

public class Calculator {

//	在Calculator.java裡有個自訂
//	方法為powerXY(int x, int y),功能是會計算x的y次方並回傳結果。 

	public double powerXY(int x , int y ) throws CalException {
		
		if ( x == 0 && y == 0 ) {
			 throw new CalException("x與y不可同時為0");
			 }
		
			if(y < 0 && x != 1 && x != -1) {
	            throw new CalException("負次方結果不為整數");
	        }

	        return Math.pow(x, y);
		}
	}
		
	

