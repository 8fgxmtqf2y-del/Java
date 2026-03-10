package Test1212;

import java.util.Scanner;

public class Test010 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.print("請輸入年消費金額:");
		int amount = sc.nextInt();

		System.out.println("年消費金額為:" + amount);

		if (amount >= 50000) {
			System.out.println("恭喜!因您的年消費金額已達標，已升級為VIP會員。");
			System.out.println("VIP會員享有專屬禮品(價值1000元)。");
		}
	}

}
