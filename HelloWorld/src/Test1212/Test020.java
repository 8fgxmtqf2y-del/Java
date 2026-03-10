package Test1212;

import java.util.Scanner;

public class Test020 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.print("請輸入您的年齡:");
		int age = sc.nextInt();
		System.out.println("年齡:" + age + "歲");

		if (age < 12) {
			System.out.println("票卷類型: 兒童票");
			System.out.println("票價 :150元");
		} else if (age < 65) {
			System.out.println("票卷類型: 成人票");
			System.out.println("票價 :250元");
		} else {
			System.out.println("票卷類型: 銀髮票");
			System.out.println("票價 :180元");

		}

	}
}
