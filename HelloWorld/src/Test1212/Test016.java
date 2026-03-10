package Test1212;

import java.util.Scanner;

public class Test016 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.print("請輸入您的平均成績:");
		int score = sc.nextInt();
		
		if (score >= 95) {
			System.out.println("您的成績為:"+ score+"分"+ "，特優獎學金:10000元");
		}else if(score >=90){
			System.out.println("您的成績為:"+ score+"分"+ "，優等獎學金:5000元");
		}else if(score >=85){
			System.out.println("您的成績為:"+ score+"分"+ "，甲等獎學金:2000元");
		}else{
			System.out.println("您的成績為:"+ score+"分"+ "，無獎學金");
		}
		
	}
	}
