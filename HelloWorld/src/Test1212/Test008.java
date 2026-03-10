package Test1212;

import java.util.Scanner;

public class Test008 {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.print("請輸入購買金額:");

		int amount = sc.nextInt();

		if (amount >= 1000) {

			int deliveryFee = 80;
			int total = amount + deliveryFee;
			System.out.println("購買金額為:" + amount + "，運費為:" + deliveryFee + "，總金額為:" + total);
		}
	}
}
