package Test1212;

import java.util.Scanner;

public class Test019 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.print("請輸入您的身高:");
		double h = sc.nextDouble();
		System.out.print("請輸入您的體重:");
		double w = sc.nextDouble();
		
		double BMI = w/Math.pow(h/100, 2); //Math.pow 次方 (Math.pow(底數,次方數))
				
		if ( BMI<18.5) {
			System.out.println("過輕");
		}else if(BMI <24){
			System.out.println("正常");
		}else if(BMI <27){
			System.out.println("過重");
		}else{
			System.out.println("肥胖");
		}
		
	}
}
