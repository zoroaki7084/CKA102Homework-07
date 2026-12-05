package hw7;

import java.io.*;

public class ex1 {
//	請寫一個程式讀取這個Sample.txt檔案,並輸出以下訊息:
//	Sample.txt檔案共有xxx個位元組,yyy個字元,zzz列資料

	public static void main(String[] args) {
		
		long bytes = 0;
		int chars = 0;
		int lines = 0;
		
		File file = new File("src/hw7/Sample.txt");
		try {
			bytes = file.length();

			BufferedReader br = new BufferedReader(new FileReader(file));

			String line;

			while ((line = br.readLine()) != null) {
				chars += line.length();
				lines++;

			}

			br.close();

			System.out.println("Sample.txt檔案共有" + bytes + "個位元組," + chars + "個字元," + lines + "列資料");

		} catch (IOException e) {
			e.printStackTrace();

		}

	}
}
