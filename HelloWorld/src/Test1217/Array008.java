package Test1217;

import java.util.Arrays;
import java.util.Collections;

public class Array008 {

	public static void main(String[] args) {

		Integer[] arr = { 25, 15, 98, 15, 52, 81 };
		// 排序陣列
		Arrays.sort(arr, Collections.reverseOrder());
		System.out.println("倒序:");
		for (Integer array : arr) {
			System.out.print(array + " ");
		}

	}
}