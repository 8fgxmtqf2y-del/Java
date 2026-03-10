package ConsoleGame;

public class GuessNumber {

	// 目標數字
	private int target;
	// 猜的次數
	private int guessCount = 0;
	// 最大可猜次數
	private int maxCount = 10;

	// 建構子 : 設定範圍並產生變數
	public GuessNumber(int min, int max) {
		super();
		this.target = (int) (Math.random() * (max - min + 1)) + 1;
		this.guessCount = 0;
	}

	// 檢查玩家猜的數字
	public String check(int guess) {
		guessCount++;

		if (guess > target) {
			return "太大了";
		} else if (guess < target) {
			return "太小了";
		} else {
			return "猜對了";
		}
	}

	// 判斷是否超過猜的次數
	public boolean isGameOver() {
		return guessCount >= maxCount;
	}

	// 回傳猜的次數
	public int getGuessCount() {
		return guessCount;
	}

	// 提示接近或距離遠
	public String getHint(int guess) {
		int diff = Math.abs(guess - target);
		return diff <= 10 ? "很接近了" : "距離很遠";
	}

	// 取得正確答案
	public int getTarget() {
		return target;
	}
}
