package Test1212;

import java.util.Scanner;

public class Test021 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.print("請輸入數字(1~7):");
		int day = sc.nextInt();
		String week;

		switch (day) {
		case 1: {

			week = "今天星期一";
			break;
		}
		case 2:
			week = "今天星期二";
			break;
		case 3:
			week = "今天星期三";
			break;
		case 4:
			week = "今天星期四";
			break;
		case 5:
			week = "今天星期五";
			break;
		case 6:
			week = "今天星期六";
			break;
		case 7:
			week = "今天星期日";
			break;
		default:
			week = "輸入錯誤";
		}
		System.out.println(week);
	}
}
