package hw7;

import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;

public class ex2 {
//	請寫一隻程式,能夠亂數產生10個1~1000的整數,並寫入一個名為Data.txt的檔案裡 (請使用
//			append功能讓每次執行結果都能被保存起來)

//	1.建立亂數產生器 Random。
//	2.使用 for 迴圈執行 10 次。每次產生 1～1000 的整數。
//	3.建立 FileWriter，開啟 append 模式。
//	4.使用 write() 將數字寫入 Data.txt。
//	5.關閉檔案，確保資料保存。
	public static void main(String[] args) {

		Random r = new Random();

		try {
			FileWriter fw = new FileWriter("Data.txt", true);

			for (int i = 0; i < 10; i++) {
				int num = r.nextInt(1000) + 1;
				fw.write(String.valueOf(num));
				fw.write(System.lineSeparator());
			}

			fw.close();

		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}
