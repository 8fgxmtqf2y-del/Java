package Test1215;

import java.util.Scanner;

public class Do_while1215_003 {

	public static void main(String[] args) {

		String startEnd;
		do {
			System.out.println("====開始遊戲====");
			System.out.println("====結束遊戲====");
			System.out.print("是否再玩一次(Y/N):");
			Scanner sc = new Scanner(System.in);
			
			startEnd=sc.nextLine();
		}while(!"N".equalsIgnoreCase(startEnd)); //equalsIgnoreCase 改大寫
	
	}

}
