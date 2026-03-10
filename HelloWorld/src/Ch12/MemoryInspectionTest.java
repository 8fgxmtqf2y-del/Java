package Ch12;

import org.junit.jupiter.api.Test;

class MemoryInspectionTest {

	@Test
	void test() {

//		String s1 = "A";
//		String s2 = new String("A");
//		s1 == s2 結果為何?
//		output: false
//		s1 在 String Pool,s2 在 Heap,記憶體位址不同。
		String s1 = "A";
		String s2 = new String("A");
		System.out.println("Q1:" + (s1 == s2));

//		若 String str = " "; (兩空白),下列何者回傳 true?
//		str.isBlank();專門用來偵測「只有空白字元」的字串。
//		isEmpty() 看長度,長度為 2 所以是 false。
		String str = "  ";
		System.out.println("Q2:" + (str.isBlank()));

		
////		String a = "Test";
//		a.toUpperCase();
//		System.out.println(a); 印出什麼?
//		String 是不可變的。toUpperCase() 產生了新物件,但沒有變數去接收它,原變數 a 仍指向舊內容(Test)。
		String a = "Test";
		a.toUpperCase();
		System.out.println("Q3:" + a);

		
//		寫出檢查 input「既不為null 也不為空字串」的判斷式。
//		Null Safe Check 
		String input = "";
		if (input != null && input.length() > 0) {
			
		}

	}
}
