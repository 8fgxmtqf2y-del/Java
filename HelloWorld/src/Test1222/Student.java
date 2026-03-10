package Test1222;

public class Student {

	private String name;
	private static int totalCount = 0; // 全校學生總數

	public Student(String name) {
		this.name = name;
		Student.totalCount++; // 每建立一個學生就 +1
	}

	// 取得全校學生總數
	public static int getTotalCount() {
		return totalCount;
	}
}
