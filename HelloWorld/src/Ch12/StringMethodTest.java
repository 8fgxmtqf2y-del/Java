package Ch12;

import org.junit.jupiter.api.Test;

class StringMethodTest {

	@Test
	void test() {

//		執行"012345".substring(2, 5)的結果為何?
		System.out.println("Q1:" + "012345".substring(2, 5));

//		將 str 中所有 "Java" 替換為 "Python",應使用?
		String s = "Java";
//		s.replace(old, new) 新的值取代舊的值
		System.out.println("Q2:"+s.replace("Java", "Python"));

//		filename = "report.docx",取出副檔名"docx"。
		String filename = "report.docx";
		int dot = filename.lastIndexOf(".");
//		口訣:包頭不包尾 (Start Inclusive, End Exclusive)
		String ext = filename.substring(dot + 1);

		System.out.println("Q3:"+ext); // docx

//		將 "A,B,C" 切割後用 "-" 重新組合成 "A-B-C"。
		String str = "A,B,C";
		String[] parts = str.split(","); // 用,來分割 得到陣列["A","B","C"]
		String result = String.join("-", parts); // 用 "-" 重新組合
		System.out.println("Q4:"+result);
	}

}
