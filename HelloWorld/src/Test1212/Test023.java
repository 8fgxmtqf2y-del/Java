package Test1212;

import java.util.Scanner;

public class Test023 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.print("請輸入交通工具名稱(統一使用英文小寫):");
		String tra = sc.nextLine();
		String speed;

		switch (tra) {
		case "bicycle":
			tra = "腳踏車";
			speed = "時速 30km";
			break;
		case "car":
			tra = "汽車";
			speed = "時速 200km";
			break;
		case "train":
			tra = "火車";
			speed = "時速 300km";
			break;
		case "airplane":
			tra = "飛機";
			speed = "時速 900km";
			break;
		default:
			speed = "未知交通工具";
		}
		System.out.println(tra + speed);
	}
}
