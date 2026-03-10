package ConsoleGame;

import java.util.Scanner;

public class TypingGameTest {

	public static void main(String[] args) {

		TypingGame game = new TypingGame();
		Scanner sc = new Scanner(System.in);

		System.out.println("-----------遊戲開始-----------");

		while (true) {
			
			// 剛開始遊戲洗牌題目
			game.shuffleQuestions();
			// 開始遊戲時間
			game.startTimer();
			// 印出題目
			for (String question : game.getQuestions()) {
				System.out.println(question);
				System.out.print("請輸入以上的單字或句子:");
				String input = sc.nextLine();
				// 回傳確認答案
				game.checkAnswer(input, question);
			}
			// 遊戲結束時間
			game.endTimer();
			System.out.println("=====最終結果=====");
			// 顯示最終結果
			game.showResult();
			System.out.println("================");

			// 重新遊戲
			System.out.println("是否再次進行遊戲?(Y/N)");
			String ask = sc.nextLine();

			if (ask.equalsIgnoreCase("Y")) {
				game.resetGame();
				System.out.println("-----------重新開始遊戲-----------");
			} else {
				sc.close();
				System.out.println("--------遊戲結束，感謝遊玩！--------");
				break;
			}
		}
	}
}
