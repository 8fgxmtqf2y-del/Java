package HelloWorld;

public class Test003 {

	public static void main(String[] args) {

		int tickNumber = 0;
		
		String callNumber = "第" + (++tickNumber) + "位客人" + "您抽到的號碼是:" + (tickNumber);
		
		System.out.println(callNumber);
		callNumber = "第" + (++tickNumber) + "位客人" + "您抽到的號碼是:" + (tickNumber);
		System.out.println(callNumber);
		callNumber = "第" + (++tickNumber)  + "位客人" + "您抽到的號碼是:" + (tickNumber);
		System.out.println(callNumber);
		System.out.println("今日已發出" + (tickNumber) +"張號碼牌");
		
	}

}
