package Test1212;

import java.util.Scanner;

public class Test011 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.print("請輸入考試分數:");
		int score = sc.nextInt();

		System.out.println("考試分數為:" + score);

		if (score >= 60) {
			System.out.println("通過，無須重考");
			
		}
		else {
			System.out.println("不通過，需要重考");
		}
	}

}
