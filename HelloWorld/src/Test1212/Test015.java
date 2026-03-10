package Test1212;

import java.util.Scanner;

public class Test015 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.print("請輸入購買金額:");
		int amount = sc.nextInt();
		System.out.print("請輸入是否為會員:");
		boolean vip =sc.nextBoolean();
		

		
		if ( vip) {
			 double m= amount *0.9;
			System.out.println("原價為:"+amount+"打折後金額為:"+m);

		} else {
			
			System.out.println("原價為:"+amount);

		}
		
	}

}
