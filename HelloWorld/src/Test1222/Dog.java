package Test1222;

public class Dog extends Animal {

	public String name = "狗";

	@Override
	public void makeSound() {
		System.out.println(name + "說:汪汪汪");
	}

}
