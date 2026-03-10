package TheGatekeeper;

public interface Payable {

//	執行付款
	void pay(int amount);
	
//	顯示帳號資訊 (遮罩後)
	String getDisplayInfo();
}
