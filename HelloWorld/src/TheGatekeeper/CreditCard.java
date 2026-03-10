package TheGatekeeper;

public class CreditCard implements Payable {

	private String cardNumber;

	public CreditCard(String cardNumber) {

		this.cardNumber = cardNumber;

	}

	@Override
	public void pay(int amount) {

		System.out.println("信用卡刷卡中... 金額:$" + amount);

	}
	
	@Override
	public String getDisplayInfo() {
//		顯示後四碼
		String last4 = cardNumber.substring(cardNumber.length()-4);
		return "****-****-****-" + last4;
	}
}
