package Test1217;

public class Array011 {

	public static void main(String[] args) {

		int[] arr = { 1, 2, 3, 4, 5 };

		System.out.print("原本的陣列:");
		for (int array : arr) {

			System.out.print(array + " ");

		}
		arr[1] = 99;
		System.out.println("");
		System.out.print("改成99的陣列:");
		for (int a : arr) {

			System.out.print(a + " ");

		}
	}
}
