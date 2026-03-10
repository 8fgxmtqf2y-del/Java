package ConsoleGame;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Collections;

public class TypingGame {

	// 題目清單
	private ArrayList<String> questions;
	// 答對題數
	private int correctCount;
	// 答錯題數
	private int wrongCount;
	// 開始時間
	private LocalDateTime startTime;
	// 結束時間
	private LocalDateTime endTime;

	// 無參數建構子
	public TypingGame() {
		super();
		questions = new ArrayList<>(); // 初始化題目清單
		// 新增題目
		questions.add("Apple");
		questions.add("Hello World");
		questions.add("Typing game");

		// 初始化
		correctCount = 0;
		wrongCount = 0;
	}
	// 取得題目清單
	public ArrayList<String> getQuestions() {
		return questions;
	}

	// 判斷輸入是否正確
	public void checkAnswer(String input, String answer) {
		// 防呆
		// 不能輸入空白
		if (input == null || input.trim().isEmpty()) {
			System.out.println("不能輸入空白!");
			return;
		}
		// 判斷是否輸入正確
		if (input.equalsIgnoreCase(answer)) {
			// 答對 -> 答對題數 +1
			correctCount++;
			System.out.println("答對了!");
		} else {
			// 答錯 -> 答錯題數 +1
			wrongCount++;
			System.out.println("答錯了!");
		}
	}

	// 計算正確率
	public double getAccuracy() {
		// 如果還沒答題，正確率為 0
		if (correctCount + wrongCount == 0) {
			return 0;
		}
		// 計算成功率
		double raw = (double) correctCount / (correctCount + wrongCount) * 100;
		return Math.round(raw * 100) / 100.0; // 保留兩位小數
	}

	// 計算花費時間
	public double getElapsedTime() {
		long millis = ChronoUnit.MILLIS.between(startTime, endTime);
		return millis / 1000.0;
	}

	// 重新進行遊戲	
	public void resetGame() {
		correctCount = 0;
		wrongCount = 0;
	}

	// 遊戲開始前洗牌題目
	public void shuffleQuestions() {
		Collections.shuffle(questions);
	}

	// 顯示最終結果
	public void showResult() {
		System.out.println("答對題數:" + correctCount + "題");
		System.out.println("答錯題數:" + wrongCount + "題");
		System.out.println("正確率:" + getAccuracy() + "%");
		System.out.println("總共花了:" + String.format("%.2f", getElapsedTime()) + "秒!");
	}

	// 開始計時
	public void startTimer() {
		startTime = LocalDateTime.now();
	}

	// 結束計時
	public void endTimer() {
		endTime = LocalDateTime.now();
	}
}
