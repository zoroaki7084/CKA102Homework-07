package hw7;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class ex3 {
//	請從無到有試著完成一個方法名為copyFile,這個方法有兩個參數。呼叫此方法時,第一個參數所
//	代表的檔案會複製到第二個參數代表的檔案

	public static void copyFile(String source, String target) {

		try {
			FileReader fr = new FileReader(source);
			FileWriter fw = new FileWriter(target);

			int ch;
			while ((ch = fr.read()) != -1) {
				fw.write(ch);
			}

			fr.close();
			fw.close();

		} catch (IOException e) {

			e.printStackTrace();
		}

	}

	public static void main(String[] args) {

		copyFile("Data.txt", "Backup.txt");

		System.out.println("檔案複製完成！");
	}
}
