package Test1217;

import java.util.Arrays;

public class Array006 {

	public static void main(String[] args) {

		int[] arr = { 25,15,98,15,52,81 };
		//排序陣列
		Arrays.sort(arr);
			
		for (int array : arr) {
			System.out.print(array+" ");
		}

	}
}