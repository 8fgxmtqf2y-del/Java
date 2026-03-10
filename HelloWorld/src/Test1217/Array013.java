package Test1217;

import java.util.Arrays;
import java.util.Collections;

public class Array013 {

	public static void main(String[] args) {

		Integer[] arr = { 1, 2, 3, 4, 5 };

		Arrays.sort(arr, Collections.reverseOrder());
		for (Integer array :arr) {
			
			System.out.print(array+" ");
		}
	}
}
