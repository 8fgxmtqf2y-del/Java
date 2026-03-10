package Test1212;

import java.util.Scanner;

public class Test018 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.print("請輸入您的體溫:");
		double tem = sc.nextDouble();
		System.out.println("您的體溫:" + tem + "度");

		if (tem < 36) {
			System.out.println("體溫過低，建議保暖");
		} else if (tem <= 37.5) {
			System.out.println("體溫正常");
		} else if (tem <= 38) {
			System.out.println("輕微發燒，請多休息或就醫");
		} else {
			System.out.println("高燒，建議立即就醫");
		}

	}
}
