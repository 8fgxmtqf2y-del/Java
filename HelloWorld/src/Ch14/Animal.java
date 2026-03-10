package Ch14;

public class Animal {
	
	// 屬性
	protected String name;
	
	// 有參數建構子
	public Animal(String name) {
		this.name = name;
		System.out.println("Animal init");
	}
	
}