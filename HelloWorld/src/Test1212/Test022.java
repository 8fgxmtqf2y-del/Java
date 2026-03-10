package Test1212;

import java.util.Scanner;

public class Test022 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.print("請輸入月份數字(1~12):");
		int month = sc.nextInt();
		String day;
		System.out.print(month);

		switch (month) {
		case 1:
		case 3:
		case 5:
		case 7:
		case 8: {

			day = "月有31天";
			break;
		}
		case 4:
		case 6:
		case 9:
		case 11:
			
			day = "月有30天";
		case 2:
			day = "月有28天";
			break;

		default:
			day = "月份不存在";
		}
		System.out.println(day);
	}
}
