package Test1219;

public class Student extends People {

	// 建立屬性
	private String name;

	int age;

	String studentId;

	double score;

	String school;


	String hobby;

	public String getName() {
		return name;
	}
	
	public void setName(String name) {
		this.name = name;
	}

	public Student() {
		this.score = 0; // 預設成績
		this.school = "Unknown"; // 預設學校
//		System.out.println("無參數建構子被呼叫:");
	}

	Student(String name, int age, double score, String school) {
//		System.out.print("有參數建構子被呼叫:");
		this.name = name; // name 為必填欄位 (強制要求)

		// 年齡合法性驗證
		if (age < 0) {
			this.age = 0; // 錯誤資料修正
		} else {
			this.age = age;
		}
		// 成績合法性驗證
		if (score < 0 || score > 100) {
			this.score = 0; // 錯誤資料修正
		} else {
			this.score = score;
		}

		// 如果 school 沒填，就給預設值
		if (school == null || school.isEmpty()) {
			this.school = "Unknown";
		} else {
			this.school = school;
		}
	}

//	// 加入方法
//	void study() {
//		System.out.println(name + "正在認真學習中");
//	}
//
//	String rest() {
//		return name + ("下課了，準備休息");
//	}
//
//	String eat(String food) {
//		return name + "正在吃" + food;
//	}
//
//	void play(Boolean outdoors) {
//		if (outdoors) {
//			System.out.println(name + "正在戶外玩耍");
//		} else {
//			System.out.println(name + "正在室內玩耍");
//		}
//	}
//
//	void takeExam() {
//		System.out.println("即將考試了，所以....");
//		study();
//	}

}
