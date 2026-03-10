package TheGatekeeper;

public class CheckoutMachine {

//	方法 A:原價結帳 
	public void process(Payable p, int amount) {
		System.out.println("使用的帳號:" + p.getDisplayInfo());
		p.pay(amount);
	}
	
//	方法 B:優惠卷結帳
	public void process(Payable p, int amount, String discountCode) {
//		預設金額
		int finalAmount = amount;
		
		if (discountCode.startsWith("SALE_")) {
			int discount = Integer.parseInt(discountCode.substring(5));
			finalAmount = amount - discount;
		}else if(discountCode.startsWith("OFF_")) {
			int percent = Integer.parseInt(discountCode.substring(4));
			finalAmount = amount * (100 - percent) / 100;
		}
		
		System.out.println("使用優惠碼 ["+ discountCode + "]，折扣後金額為 $" + finalAmount);
		System.out.println("使用的帳號:" + p.getDisplayInfo());
		p.pay(finalAmount);
	}
}
