package Test1215;

public class Break_continue_1215_001 {

	public static void main(String[] args) {

//		int num = 1;
//		while (num <= 30) {
//			
//			System.out.println(num);
//			break;
//		}
//		System.out.println("找到完美平方數:" + num);
		
		for(int i = 2 ; i <=30 ; i++) {
			// 根號4 -> 2			/ 1 = 2...0
			// 根號2 -> 1.1414	/ 1 = 1...1414
			if((Math.sqrt(i)%1) == 0) {
				System.out.println("完美平方:"+i);
				break;
			}
			
			System.out.println("不完美平方:"+i);
		}
		
		System.out.println("迴圈外的程式");
		
	}
}
