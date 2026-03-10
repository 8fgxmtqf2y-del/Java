package Ch12;

import org.junit.jupiter.api.Test;

class StringBuilderTest {

	@Test
	void test() {
		
//		關於 StringBuffer/Builder 何者正確?
//		StringBuilder 非同步,少鎖定機制,效能最快。
		
//		若當前容量 10,溢位時新容量通常變為多少?
//		 公式:old * 2 + 2。 
//		(10 * 2 + 2 ) = 22
		
//		產生 "ABC",反轉為"CBA" 並轉回 String。
		String result = new StringBuilder("ABC").reverse().toString();
		System.out.println(result);
		
//		用 delete 將 "HelloWorld" 變為 "Hello"。
		StringBuilder sb = new StringBuilder("Hello World");
		System.out.println(sb.delete(5, 11));
	}

}
