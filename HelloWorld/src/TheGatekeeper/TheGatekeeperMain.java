package TheGatekeeper;

import java.util.Scanner;

public class TheGatekeeperMain {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
//		郵箱驗證物件
		EmailValidator emaiValidator = new EmailValidator();
//		密碼驗證物件
		PasswordValidator passwordValidator = new PasswordValidator();
		
		
		System.out.println("========會員驗證守門員========");
		
//		----登入驗證----
		System.out.print("請輸入 電子郵箱:");
		String emailInput = sc.nextLine();

		System.out.print("請輸入 密碼:");
		String passwordInput = sc.nextLine();
		
//		驗證郵箱和密碼
		boolean emailOk = emaiValidator.validate(emailInput);
		boolean passwordOk = passwordValidator.validate(passwordInput);

		if(!emailOk || !passwordOk) {
			System.out.println("登入失敗，請檢查帳號或密碼格式。");
			sc.close();
			return;
		}
		System.out.println("登入成功，歡迎進入付款流程!");
		
//		----建立支付工具----
//		信用卡付款物件
		CreditCard credictCard = new CreditCard("1234567812345678");
		DigitalWallet digitalWallet = new DigitalWallet("0912345678");
		
		CheckoutMachine checkoutMachine = new CheckoutMachine();

//		---選擇支付方式---
		System.out.print("請選擇支付方式(1-信用卡, 2-電子錢包):");
		int choice = sc.nextInt();
		System.out.print("請輸入金額: ");
		int amount = sc.nextInt();
		sc.nextLine();
		
		Payable payment;
		if(choice == 1) {
			payment = credictCard;
		}else {
			payment = digitalWallet;
		}
		
//		---選擇是否使用優惠券---
		System.out.println("是否使用優惠券? (y/n)");
		String useCoupon = sc.nextLine();
		
		if(useCoupon.equalsIgnoreCase("y")) {
			System.out.print("請輸入優惠碼 (ex: SALE_20 or OFF_10): ");
			String discountCode = sc.nextLine();
			checkoutMachine.process(payment, amount,discountCode);
		}else {
			checkoutMachine.process(payment, amount);
			}
		
		sc.close();
	
	}

}
