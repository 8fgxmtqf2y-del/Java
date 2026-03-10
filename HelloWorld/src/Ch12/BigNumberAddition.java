package Ch12;

import static org.junit.Assert.assertArrayEquals;

import java.util.Arrays;

import org.junit.jupiter.api.Test;

class BigNumberAddition {

	@Test
	void test() {
		int[] digits = {1, 9};
		
        StringBuilder sb = new StringBuilder();
//        用來進位 +1
        int carry = 1;
//        從最右邊(個位數)開始，往左邊一格一格計算
//        i 代表現在算到哪一個位數
        for (int i = digits.length - 1;i >= 0;i--) {
//        	把這一位數的數字 digits 加上 進位 carry
        		int sum  = digits[i] + carry;
//        	如果加起來是 10 這一位只能寫 0
        		sb.append(sum % 10);
        		
//        	如果加起來超過 10 就要留給下一位
//        	如果沒超過 10 carry就變回 0
        		carry = sum / 10;
        }
//      如果全部算完 carry 還是 1 (99 + 1 變 100)
//      要把最後的 1 補在最前面
        if (carry > 0) {
        	sb.append(carry);
        }
        
        sb.reverse();
        int[] result = new int[sb.length()];
        for (int i= 0;i < sb.length();i++) {
        		result[i] = sb.charAt(i) - '0';
        }
        System.out.println(Arrays.toString(result));
        
        int[] expected = {2, 0};
        assertArrayEquals(expected, result);
	}

}
