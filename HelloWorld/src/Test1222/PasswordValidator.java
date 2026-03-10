package Test1222;

public class PasswordValidator {
	String pwd;
	
	public static boolean isStrongPassword(String pwd) {
		if (pwd == null || pwd . length() < 8 ) {
			return false;
		}
		boolean hasUpper = pwd.matches(".*[A-Z].*");
		boolean hasLower = pwd.matches(".*[a-z].*");
		boolean hasDigit = pwd.matches(".*\\d.*");
		
		return hasUpper && hasLower && hasDigit;
	}
}
