package Test1212;

import java.util.Scanner;

public class Test014 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.print("請輸入存款金額:");
		int amount = sc.nextInt();

		System.out.print("存款金額為:" + amount + "元");

		double interest;
		double annualInterest;
		double total;

		if (amount >= 500000) {
			interest = 0.03;
			System.out.println("，年利率為3%");

		} else {
			interest = 0.02;
			System.out.println("年利率為2%");

		}
		annualInterest = amount * interest;
		total = amount + annualInterest;

		total = Math.round(total)  //Math.round()用來四捨五入

		;
		System.out.println("一年後利息為:" + annualInterest);
		;
		System.out.println("一年後總存款為:" + total + "元");
	}

}
