package Test1222;

import org.junit.jupiter.api.Test;

class StaticTest {

	@Test
	void GeometryTest() {
		double area1 = Geometry.triangleArea(10, 5);
		double area2 = Geometry.triangleArea(7, 3);
		System.out.println("面積1:" + area1);
		System.out.println("面積2:" + area2);
	}

	@Test
	void WithdrawalTest() {
		BankAccount b = new BankAccount();
		b.wihdraw(100);
		System.out.println(b.getBalance());

	}

	@Test
	void PasswordValidatorTest() {
		boolean strong = PasswordValidator.isStrongPassword("MyPass123"); // true
		boolean weak = PasswordValidator.isStrongPassword("abc"); // false
		System.out.println(strong);
		System.out.println(weak);
	}

	@Test
	void AnimalSoundTest() {
		Animal animal1 = new Dog();
		Animal animal2 = new Cat();
		animal1.makeSound();
		animal2.makeSound();
		System.out.println(animal1);
		System.out.println(animal2);
	}

	@Test
	void StudentCountTest() {
		Student s1 = new Student("Alice");
		Student s2 = new Student("Bob");
		Student s3 = new Student("Charlie");

		System.out.println(Student.getTotalCount());
	}

	@Test
	void LibraryTest() {
		libraryBook b1 = new libraryBook("三隻小豬", "A00-1");
		libraryBook b2 = new libraryBook("小紅帽", "A00-2");

		// 借閱第一次 : 可借閱成功
		b1.borrowBook();
		// 同一本書，在未歸還的情況下 : 借閱失敗
		b1.borrowBook();

		// 歸還 : 歸還成功
		b1.returnBook();
		// 同一本書，再次歸還 : 歸還失敗
		b1.returnBook();

		// 同一本書再次租借
		b1.borrowBook();

		System.out.println("目前圖書館總書籍數量為:" + libraryBook.getBooksCount());
	}
}
