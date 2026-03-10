package Test1219;

public class StudentTest {

	public static void main(String[] args) {

		// 存取屬性
		
		//用「無」參數建構子建立一個學生物件
		Student s = new Student();
		
		//用「有」參數建構子建立第二個學生物件
		Student s1 = new Student("小明", 18,99,"大學");
		
		//印出兩個學生的資訊
		System.out.println("無參數建構子---"+"名字:"+s.getName()+";年齡:"+s.age+";成績:"+s.score+"學校:"+s.school);
		System.out.println("有參數建構子---"+"名字:"+s1.getName()+";年齡:"+s1.age+";成績:"+s1.score+"學校:"+s1.school);
		
		//測試錯誤資料
		Student s2 = new Student("小明",-10,150,"");
		System.out.println("名字:"+s2.getName()+";年齡:"+s2.age+";成績:"+s2.score+";學校:"+s2.school);

//		s.name = "小明";
//		s.age = 11;
//		s.studentId = "1140111";
//		s.score = 52;
//		s.hobby = "打球";
//
//		System.out.println(
//				"名字: " + s.name + "\n" + "年齡: " + s.age + "\n" + "學號: " + s.studentId + "\n" + "興趣: " + s.hobby + "\n");
//
//		System.out.println("姓名:" + s1.name + "年齡:" + s1.age);
//		System.out.println("name:" + s.name + "\nage:" + s.age);
//		s.name = "變更資料";
//		System.out.println("name:" + s.name + "\nage:" + s.age);

		
	}
}