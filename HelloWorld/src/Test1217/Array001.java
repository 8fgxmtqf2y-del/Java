package Test1217;

public class Array001 {

	public static void main(String[] args) {

		//普通for迴圈
		int[] arr = { 25, 15, 98, 15, 52, 81 };

		int sum = 0;

		for (int i = 0; i < arr.length; i++) {

			sum += arr[i];
		}
		System.out.println("總和為:"+sum);
		
		//for each 迴圈
		int[] arr2 = { 25, 15, 98, 15, 52, 81 };
		int sum2 = 0;
		//將陣列 arr 裡的每個值，一個一個取出來放到變數 a
		for (int a:arr2) {
			 
			sum2 += a;
		}
		System.out.println("總和為:"+ sum2);
		
	}

}
