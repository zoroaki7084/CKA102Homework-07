package hw5;

import java.util.Random;

public class ex5 {
//	身為程式設計師的你,收到一個任務,要幫系統的註冊新增驗證碼的功能,請設計一個方法
//	genAuthCode(),當呼叫此方法時,會回傳一個8位數的驗證碼,此驗證碼內容包含了英文大小寫
//	與數字的亂數組合,如圖:

	public static String genAuthCode() {

		String str = "abcdefghijklmnopqrstuvwxyz" + "ABCDEFGHIJKLMNOPQRSTUVWXYZ" + "0987654321";

		Random r = new Random();

		String code = "";

		for (int i = 0; i < 8; i++) {
			int num = r.nextInt(str.length());

			char c = str.charAt(num);

			code = code + c;
		}
		return code;
	}

	public static void main(String[] args) {

		System.out.println(genAuthCode());
	}
}
