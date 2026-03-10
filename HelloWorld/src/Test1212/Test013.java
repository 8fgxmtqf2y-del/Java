package Test1212;

import java.util.Scanner;

public class Test013 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.print("請輸入停車時數:");
		int parkTime = sc.nextInt();

		if (parkTime <= 1) {
			System.out.println("免費");

		} else {
			int Fee = parkTime * 30;
			System.out.println("停車費用每小時30元" + "，應付:" + Fee + "元");
		}
	}

}
