package Test1218;

public class ArrayA004 {

	public static void main(String[] args) {

		int[][] matrix = { { 3, 7, 2 }, { 9, 1, 5 }, { 4, 8, 6 }, { 2, 10, 3 } };
		
		int max = matrix[0][0]; 
		
		for (int i = 0; i < matrix.length; i++) {

			for (int j = 0; j < matrix[i].length; j++) {

				if (matrix[i][j] > max) {

					max = matrix[i][j];
					

				}

			}

		}
		System.out.println("最大值:"+max);
	}
}
