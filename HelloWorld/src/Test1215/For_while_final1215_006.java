package Test1215;

public class For_while_final1215_006 {

	public static void main(String[] args) {

		int result = 0;
		for (int i = 2; i <= 9; i++) {

			for (int j = 2; j <= 9; j++) {

				result = i * j;
				if (result <= 30 && result >= 10) {

					System.out.println(i + "x" + j + "=" + result);
				} 
			}
		}
	}
}