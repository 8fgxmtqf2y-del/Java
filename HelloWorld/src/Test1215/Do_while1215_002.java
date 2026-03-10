package Test1215;

import java.util.Scanner;

public class Do_while1215_002 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		int order;
		do {
			System.out.println("1、新增餐點");
			System.out.println("2、取消餐點");
			System.out.println("3、結束餐點");
			System.out.print("請輸入(1~3):");
			order=sc.nextInt();
		}while(order <=0 || order >3);
	
	}

}
