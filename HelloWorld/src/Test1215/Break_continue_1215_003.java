package Test1215;

public class Break_continue_1215_003 {

	public static void main(String[] args) {

		int i = 100; // 被除數
		int num = 10; // 除數

		while (true) {

			if (num <= 0) {
				System.out.println("停止:除數無效");
				break;
			}
			System.out.println(i + "/"+ num +"="+i / num);
			num -= 2;
		}

	}

}
