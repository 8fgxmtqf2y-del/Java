package TheGatekeeper;

public class PasswordValidator extends InputValidator{

//	驗證密碼的規則
//	至少一個大寫字母 (?=.*[A-Z])
//	至少一個數字 (?=.*[0-9])
//	長度至少 8 .{8,}

	@Override
	public boolean validate(String input) {
		
		
		return input.trim().matches("^(?=.*[A-Z])(?=.*[0-9]).{8,}$");
	}
}
