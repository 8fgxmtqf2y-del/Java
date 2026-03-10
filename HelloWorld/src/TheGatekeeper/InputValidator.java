package TheGatekeeper;


//	抽象類別
	public abstract class InputValidator { 
		
	
//	抽象方法:驗證
		public abstract boolean validate(String input);
		
		
//	一般方法:清理字串
		public String sanitize(String input) {
//			前後空白，並轉為小寫
			return input.trim().toLowerCase(); 
		}


}
