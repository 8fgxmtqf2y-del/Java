package Test1215;

public class For_while_final1215_009 {

	public static void main(String[] args) {

		for (int i = 1; i <= 3; i++) {

			for (int j = 1; j <= 2 * i - 1; j++) {
				System.out.print("*");
			}

			System.out.println();
		}

		for (int l = 2; l >= 1; l--) {
			for (int j = 1; j <= 2 * l - 1; j++) {
				System.out.print("*");
			}
			System.out.println();
		}
	}

}
