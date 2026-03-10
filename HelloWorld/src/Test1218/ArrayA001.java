package Test1218;

public class ArrayA001 {

	public static void main(String[] args) {

		int[][] arr = { { 1, 2, 3 }, { 4, 5, 6 } };
		// 第一層:控制「行」有幾個{}
		for (int i = 0; i < arr.length; i++) {
			// 第一層:控制「列」 每一列有多少個值
			for (int j = 0; j < arr[i].length; j++) {

				System.out.print(arr[i][j] + " ");

				// for-each寫法
//				for (int[] row : arr) {
//					for (int num : row) {
//						System.out.println(num + " ");
//					}
//				}
			}
		}
	}
}
