package Test1215;

public class Break_continue_1215_004 {

	public static void main(String[] args) {

		for (int i = 1; i <= 10; i++) {
			int x = 5;
			int y = x*i;
			if (y % 2 == 0) {
				continue;
			}
			System.out.println(x+"x"+i+ "="+y);
		}

	}
}
