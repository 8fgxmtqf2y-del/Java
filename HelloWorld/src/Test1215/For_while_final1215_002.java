package Test1215;

public class For_while_final1215_002 {

	public static void main(String[] args) {

		int i = 1;
		while (i >= 1) {
			i++;
			if (i % 3 == 0 && i % 5 == 0) {
				System.out.println(i);
				break;
			}
		}

	}
}