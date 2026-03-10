package Test1215;

public class For_while_final1215_003 {

	public static void main(String[] args) {

		int sum = 0;  
		for (int i = 1;i<=100;i++) {
			
			if (i % 3 == 0 && i % 5 != 0) {
				sum += i;
			}
		}
		System.out.println("總和:"+sum);
	}
}