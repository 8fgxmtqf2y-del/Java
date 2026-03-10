package Test1215;

public class Break_continue_1215_005 {

	public static void main(String[] args) {

		for (int i = 1; i <= 100; i++) {
			
			System.out.println(i);
			if (i % 6 ==0 && i % 8 == 0 ) {
				System.out.println("找到:"+i);
				break;
			}
		}

	}
}
