package Test1222;

public class BankAccount {
	private int balance;

	public BankAccount() {
		//初始化餘額
		this.balance = 10000;
	}
	
	public void wihdraw(int money) {
		
		if (money > balance || money < 0) {
			System.out.println("提領失敗");
		} else {
			balance -= money;
			System.out.println("提領成功!" + "餘額為:" + balance);
		}
	}

	public int getBalance() {
		return balance;
	}
	
	
}

