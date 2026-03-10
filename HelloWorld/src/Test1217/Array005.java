package Test1217;

public class Array005 {

	public static void main(String[] args) {

		int[] arr = { 25, 15, 98, 15, 52, 81 };

		for (int i = 0; i < arr.length; i++) {
								//  6 - 1 = 5 - i 不用再比一次已經排好的 
			for (int j = 0; j < arr.length - 1 - i; j++) {
				//相鄰兩個值的比較
				// 範例: 25  >  15
				if (arr[j] > arr[j + 1]) {	
					// 設變數  放前面的位置   
					int temp = arr[j]; // temp = arr[0] = 25
					// 把原本的值(比較小的)，放到後面	
					arr[j] = arr[j + 1]; 	// arr[0] = 15
					//把原本後面的值，放到前面
					arr[j + 1] = temp;	// arr[1] = 25
				
				}
			}
		}

		for (int array : arr) {
			System.out.print(array + " ");
			
		}
	}

}
