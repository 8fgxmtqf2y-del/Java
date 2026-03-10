package ConsoleGame;

import java.util.Scanner;

public class GuessNumberTest {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.print("請輸入最小值：");
		int min = sc.nextInt();

		System.out.print("請輸入最大值:");
		int max = sc.nextInt();

		// 建立猜數字遊戲物件
		GuessNumber game = new GuessNumber(min, max);

		// 讓玩家猜數字
		while (true) {

			System.out.print("請輸入你猜的數字：");

			// 玩家輸入數字
			int guess = sc.nextInt();

			// 防止輸入範圍外的數字
			if (guess < min || guess > max) {
				System.out.println("請輸入 " + min + " ~ " + max + " 之間的數字！");
				continue;
			}

			String result = game.check(guess);
			System.out.println(result);

			if (result.equals("猜對了")) {
				System.out.println("你總共猜了 " + game.getGuessCount() + " 次");
				break;
			}
			// 提示距離目標數字
			System.out.println("提示：" + game.getHint(guess));

			if (game.isGameOver()) {
				System.out.println("次數用完，遊戲結束！");
				System.out.println("正確答案是：" + game.getTarget());
				break;
			}
		}
	}

}
