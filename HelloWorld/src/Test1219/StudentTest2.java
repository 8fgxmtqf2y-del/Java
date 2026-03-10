package Test1219;

import java.util.Scanner;

import org.junit.jupiter.api.Test;

class StudentTest2 {

	@Test
	void test() {
		Student get = new Student();
		System.out.println(get.getName());

		Student set = new Student();
		set.setName("設定資料");
		System.out.println(set.getName());
	}

	@Test
	void test1() {
		Scanner s = new Scanner(System.in);
		int num;
		BankAccount dep = new BankAccount();
		while (true) {
			while (true) {
				System.out.println("1、存款" + "2、提款" + "3、查詢餘額");
				num = s.nextInt();

				if (num == 1 || num == 2 || num == 3) {
					break;
				}
			}
			int m;
			switch (num) {
			case 1:
				System.out.println("請輸入存款金額:");
				m = s.nextInt();
				dep.deposit(m);
				break;
			case 2:
				System.out.println("請輸入提款金額:");
				m = s.nextInt();
				dep.wihdraw(m);
				break;
			case 3:
				System.out.println(dep.getBalance());
				break;
			}

			s.nextLine();

			String c;
			while (true) {
				System.out.println("是否繼續使用(Y/N):");
				c = s.nextLine();
				if ("Y".equalsIgnoreCase(c) || "N".equalsIgnoreCase(c)) {
					break;
				}
			}

			// 決定是否繼續使用ATM
			if("N".equalsIgnoreCase(c)) {
				System.out.println("感謝使用。");
				break;
			}
			
		}
	}
}
