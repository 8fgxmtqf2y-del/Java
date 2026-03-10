package Test1212;

import java.util.Scanner;

public class Test025 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.print("請輸入運算符號:");
		char symbol = sc.next().charAt(0);
		int a = 10;
		int b = 5;
		double c = 0;
		boolean valid = true;

		switch (symbol) {
		case '+':
			c = a + b;
			break;
		case '-':
			c = a - b;
			break;
		case '*':
			c = a * b;
			break;
		case '/':
			c = a / b;
			break;

		default:

			System.out.println("無效操作");
			valid = false;
		}
		if (valid) {
			System.out.println(a + "" + symbol + "" + b + "=" + c);
		}
	}
}
