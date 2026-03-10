package Test1217;

public class Array014 {

	public static void main(String[] args) {

		int[] scores = { 85,92,78,88,95 };

		int scoresSum = 0 ;
		for (int array : scores) {
			
			scoresSum += array;
		}
		System.out.print("成績總和:"+scoresSum);
	}
}
