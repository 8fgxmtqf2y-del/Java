package Test1217;

public class Array003 {

	public static void main(String[] args) {

		int[] arr = { 25, 15, 98, 15, 52, 81 };
		int max = arr[0];
		int min = arr[0];
		
		for (int i = 1;i < arr.length;i++) {

			if (max < arr[i]) {
				
				max = arr[i];
			}
			if (min > arr[i]) {
				
				min = arr[i];
			}
		}

		
		System.out.println("最大值為:" + max);
		System.out.println("最小值為:" + min);
	}

}
