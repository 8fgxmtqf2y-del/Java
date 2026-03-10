package TheGatekeeper;

public class EmailValidator extends InputValidator{
	
	
		@Override
		public boolean validate(String input) {

			String cleaned = sanitize(input);
			String regex = "^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$";
			return cleaned.matches(regex);
			
		}
	}

