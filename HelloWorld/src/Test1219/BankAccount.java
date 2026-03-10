package Test1219;

public class BankAccount {

	private String account;
	private String pwd;
	private String name;
	private int balance;

	// 無參數建構子
	public BankAccount() {
		super();
		this.balance = 0;
	}

	// 有參數建構子
	public BankAccount(String account, String pwd, String name, int balance) {
		super();
		this.account = account;
		this.pwd = pwd;
		this.name = name;
		this.balance = balance;
	}

	// 方法一 : withdraw() 提款
	public void wihdraw(int money) {
		// 如果提領金額 > 餘額 -> 提領失敗
		// 如果餘額為負數 -> 顯示錯誤
		if (money > balance || money < 0) {
			System.out.println("提領失敗");
		} else {
			balance -= money;
			System.out.println("提領成功!" + "餘額為:" + balance);
		}

	}

	// 方法二 : 存款
	public void deposit(int money) {
		if (money < 0) {
			System.out.println("存款失敗");
		} else {
			balance += money;
			System.out.println("存款成功! 餘額為:" + balance);
		}
	}
	//取得賬號
	public String getAccount() {
		return account;
	}
	//設置
	public void setAccount(String account) {
		this.account = account;
	}

	public String getPwd() {
		return pwd;
	}

	public void setPwd(String pwd) {
		this.pwd = pwd;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getBalance() {
		return balance;
	}

	public void setBalance(int balance) {
		this.balance = balance;
	}

}
