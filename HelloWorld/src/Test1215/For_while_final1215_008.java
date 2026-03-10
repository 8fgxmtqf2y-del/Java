package Test1215;

import java.util.Scanner;

public class For_while_final1215_008 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.print("輸入一個正整數:");
		int n = sc.nextInt();
		for (int i = 1; i <= n; i++) {

			for (int k = 1; k <= n - i; k++) {
				System.out.print(" ");
			}
			for (int j = 1; j <= i; j++) {
				System.out.print(j);
			}
			System.out.println();
		}
	}
}
