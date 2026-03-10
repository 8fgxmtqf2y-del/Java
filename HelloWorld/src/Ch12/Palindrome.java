package Ch12;

import org.junit.jupiter.api.Test;

class Palindrome {

	@Test
	void test() {
		String sb1 = ("abccba");
		String sb2 = ("hello");

		String rvsd1 = new StringBuilder(sb1).reverse().toString();
		String rvsd2 = new StringBuilder(sb2).reverse().toString();
		boolean isPal1 = sb1.equals(rvsd1);
		boolean isPal2 = sb2.equals(rvsd2);
		System.out.println(isPal1);
		System.out.println(isPal2);
	}

}
