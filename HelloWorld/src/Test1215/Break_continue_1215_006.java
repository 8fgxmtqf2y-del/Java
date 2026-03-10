package Test1215;

import java.util.Scanner;

public class Break_continue_1215_006 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		String password = "1234";
		boolean success = false;

		for (int i = 1; i <= 5; i++) {

			System.out.println("第" + i + "次嘗試");
			System.out.print("請輸入密碼:");
			String input = sc.nextLine();

			if (input.equals(password)) {
				System.out.println("登入成功!");
				success = true;
				break;
			}
		}
		if (!success) {

			System.out.println("已被鎖定");

		}
	}

}
