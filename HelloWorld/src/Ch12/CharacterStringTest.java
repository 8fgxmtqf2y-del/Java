package Ch12;

import org.junit.jupiter.api.Test;

class CharacterStringTest {

	@Test
	void test() {
		// 判斷字元 c 是否為數字?
		int c = '1';
		System.out.println("Q1:"+Character.isDigit(c));

		// 若 char d = 'A';執行Character.digit(d, 16) 的結果為何?
		// output: 10
		char d = 'A';
		System.out.println("Q2:"+Character.digit(d, 16));
		// 在 16 進位(Hex)系統中,0-9 對應數值 0-9,A-F 對應數值 10-15。所以 'A' 代表 10。

//		判斷 inputChar 是否為大寫,若是則轉小寫。
		char inputChar = 'A';
		if (Character.isUpperCase(inputChar)) {
			inputChar = Character.toLowerCase(inputChar);
		}
		System.out.println("Q3:"+inputChar);

//		檢查字串第一個字元是否為換行符號 \n。
		String str = "\nHello";
		char firstChar = str.charAt(0);
		boolean isCtrl = Character.isISOControl(firstChar);
		System.out.println("Q4:"+isCtrl);

	}

}
