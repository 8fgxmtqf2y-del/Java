package Ch14;

public class Cat extends Animal{
	
	// 建構子
	public Cat(String name) {
		super(name); // super 呼叫父類別(Animal)的建構子
		System.out.println("Cat init");
	}
	
}

