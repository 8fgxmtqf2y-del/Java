package Test1212;

import java.util.Scanner;

public class Test017 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.print("請輸入搭乘距離:");
		double tD = sc.nextDouble();
		System.out.print("您的搭乘距離為:" + tD +"km，");
		
		int baseCost = 100;
		double fare;
		double exDis;
		if (tD <= 2) {
			fare = baseCost;
			System.out.println("相對應距離:0-2km，費用為:" + Math.round(fare) + "元");
		} else if (tD <= 10) {
			exDis = tD - 2; 
			fare = baseCost + exDis * 15;
			System.out.println("相對應距離:0-2km，費用為:" + Math.round(fare) + "元");
		} else if (tD <= 20) {
			exDis = tD - 10;
			fare = 220 + exDis * 20;
			System.out.println("相對應距離:2-10km，費用為:" + Math.round(fare) + "元");
		} else {
			exDis = tD - 20;
			fare = 420 + exDis * 25;
			System.out.println("相對應距離:20km以上，費用為:" + Math.round(fare) + "元");

		}

	}
}
