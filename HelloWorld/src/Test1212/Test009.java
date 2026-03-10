package Test1212;

import java.util.Scanner;

public class Test009 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		int perdegree = 4;
		System.out.print("請輸入用電度數:");
		int usage = sc.nextInt();

		int bill = usage * perdegree;
		System.out.println("用電度數:" + usage + "度");
		System.out.println("原電費:" + bill + "元");

		if (usage <= 500) {
			double discountdBill = bill * 0.9;
			long roundedBill = Math.round(discountdBill);
			System.out.println("因用電量低於 500 度，享有 10% 折扣");
			System.out.println("折扣後電費(四捨五入):" + roundedBill + "元");

		}

	}

}
