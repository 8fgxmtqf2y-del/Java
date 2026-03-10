package Test1217;

import java.util.Arrays;

public class Array007 {

	public static void main(String[] args) {

		int[] arr = { 25, 15, 98, 15, 52, 81 };
		// 排序陣列
		Arrays.sort(arr);
		System.out.println("升序:");
		for (int array : arr) {
			System.out.print( array + " ");
		}
		System.out.println();
		
		System.out.println("降序:");
		for (int i = arr.length-1; i >= 0;i--) {
			System.out.print(arr[i]+" ");
		}
	}
}