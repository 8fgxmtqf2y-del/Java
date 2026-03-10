package TheGatekeeper;

public class DigitalWallet implements Payable{

	private String walletId;
	
	public DigitalWallet(String walletId) {

		this.walletId = walletId;
		
	}
	
	@Override
	public void pay(int amount) {
		System.out.println("電子錢包扣款中... 金額:$" + amount);
	}
	
	@Override
	public String getDisplayInfo() {
		
//		顯示前三碼
		String first3 = walletId.substring(0,3);
//		顯示後三碼
		String last3 = walletId.substring(walletId.length() - 3);
		
		return first3 + "***" + last3;
	}
}
