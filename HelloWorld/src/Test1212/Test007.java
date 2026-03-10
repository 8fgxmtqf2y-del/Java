package Test1212;

import java.util.Scanner;

public class Test007 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("請輸入行駛速度:");
		int speed = sc.nextInt();
		System.out.println("您的行駛速度為:" + speed);

		if (speed > 60) {

			int speeding = speed - 60;
			int fine = speeding * 100;
			System.out.println("您已超速" + speeding + "公里");
			System.out.println("需支付" + fine + "元");
		}

	}

}
