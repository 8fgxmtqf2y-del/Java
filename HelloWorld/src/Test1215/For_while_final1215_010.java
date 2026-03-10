package Test1215;

public class For_while_final1215_010 {

	public static void main(String[] args) {

		for (int i = 1; i <= 3; i++) {

			System.out.println("第" + i + "圈\n");
			for (int j = 1; j <= 5; j++) {
				System.out.print("外層[i]目前為:"+i);
				System.out.print("外層[j]目前為:"+j);
				System.out.println();
			}

			System.out.println("跑完第"+i+"圈");
			System.out.println("-----------");
		}

	}
}
