package Test1212;

import java.util.Scanner;

public class Test001 {

	public static void main(String[] args) {

		int principal = 10000;

		double interstRate = 0.025;

		double interest = principal * interstRate;

		double sum = principal + interest;

		System.out.println("本金" + principal + "元");
		System.out.println("利率:2.5%");
		System.out.println("利息:" + interest + "元");
		System.out.println("總金額:" + sum + "元");
	}

}
