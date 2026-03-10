package Test1212;

import java.util.Scanner;

public class Test024 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.print("請輸入英文成績等級(大寫):");
		char grade = sc.next().charAt(0);
		String gradeRange;
		String score;

		switch (grade) {
		case 'A':
			gradeRange = "90-100分";
			score = "優秀";
			break;
		case 'B':
			gradeRange = "80-89分";
			score = "良好";
			break;
		case 'C':
			gradeRange = "70-79分";
			score = "及格";
			break;
		case 'D':
			gradeRange = "60-69分";
			score = "無須改進";
			break;
		case 'F':
			gradeRange = "60分以下";
			score = "不及格";
			break;
		default:
			gradeRange = "無效";
			score = "無效的成績等級";
		}
		System.out.println(gradeRange + "，" + score);
	}
}
