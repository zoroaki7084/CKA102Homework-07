package hw7;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public class ex5 {
//	承上題,請寫一個程式,能讀取Object.ser這四個物件,
//並執行speak()方法觀察結果如何 (請利用多型簡化本題的程式設計)
	public static void main(String[] args) {
		try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("C:\\data\\Object.ser"))) {

			for (int i = 0; i < 2; i++) {
				Animal animal = (Animal) ois.readObject();
				animal.speak();
			}
			

		} catch (ClassNotFoundException | IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}
}
