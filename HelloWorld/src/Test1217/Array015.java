package Test1217;

import java.util.Scanner;

public class Array015 {

	public static void main(String[] args) {

		int[] scores = new int[5];
		String[] subjects = { "國文", "英文", "數學", "自然", "社會" };

		Scanner sc = new Scanner(System.in);

		// 請使用者輸入成績
		for (int i = 0; i <= subjects.length - 1; i++) {

			System.out.print("請輸入" + subjects[i] + "成績:");
			scores[i] = sc.nextInt();

		}
		// 排序
		// 跑幾輪
		for (int i = 0; i < scores.length - 1; i++) {
			// 實際交換
			for (int j = 0; j < scores.length - 1 - i; j++) {
				// 升序 : 第一個值 > 後面的值(+1) -> 交換
				// 降序 : 第一個值 < 後面的值 -> 交換
				if (scores[j] < scores[j + 1]) {
					// 交換成績
					int tempScore = scores[j];
					scores[j] = scores[j + 1];
					scores[j + 1] = tempScore;

					// 交換科目
					String tempSubject = subjects[j];
					subjects[j] = subjects[j + 1];
					subjects[j + 1] = tempSubject;

				}
			}
		}
		// 輸出科目
		for (String s : subjects) {
			System.out.print(s + " ");
		}
		System.out.println();
		// 輸出成績
		for (int s : scores) {
			System.out.print(s + "　");
		}

		// 顯示平均
		double scoresSum = 0;

		for (int s : scores) {

			scoresSum += s;
		}
		double scoresAvg = scoresSum / scores.length;

		System.out.println();
		System.out.println("五科成績平均:" + scoresAvg);
		System.out.println("最高分為:" + subjects[0] + " " + scores[0]);
		System.out.println("最低分為:" + subjects[subjects.length - 1] + " " + scores[scores.length - 1]);
	}
}
