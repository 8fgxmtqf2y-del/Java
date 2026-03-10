package Test1217;

public class Array010 {

	public static void main(String[] args) {

		int[] arr = { 10, 20, 30, 40, 50 };

		for (int i = 0;i <= arr.length;i++) {
			
			int a = arr[i];
			if (arr[i] == 30) {
				System.out.println(i);
				System.out.println("如果找不到印出-1");
				break;
			}
		}
	}

}