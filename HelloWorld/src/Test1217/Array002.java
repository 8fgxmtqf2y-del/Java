package Test1217;

public class Array002 {

	public static void main(String[] args) {

		int[] arr = { 25, 15, 98, 15, 52, 81 };
		int sum = 0;
		for (int a : arr) {

			sum += a;
		}

		double avg = sum / arr.length;
		System.out.println("平均為:" + avg);
	}

}
