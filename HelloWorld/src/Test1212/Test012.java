package Test1212;

import java.util.Scanner;

public class Test012 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.print("請輸入一個整數:");
		int num = sc.nextInt();

		if (num % 2 == 0) {
			System.out.println("偶數");

		} else {
			System.out.println("奇數");
		}
	}

}
