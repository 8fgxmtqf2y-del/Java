package Test1212;

import java.util.Scanner;

public class Test006 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("請輸入銷售金額:");

		int amount = sc.nextInt();

		System.out.println("銷售金額為:" + amount + "元");

		if (amount >= 100000) {
			System.out.println("恭喜達標!");
		}
	}

}
