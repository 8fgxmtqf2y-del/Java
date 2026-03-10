package Test1222;

public class Cat extends Animal{
	public String name = "貓";
	@Override
	public void makeSound() {
		
		System.out.println(name+"說:喵喵喵");
	}
}
