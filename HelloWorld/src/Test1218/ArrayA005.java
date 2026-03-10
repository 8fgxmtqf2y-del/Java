package Test1218;

public class ArrayA005 {

	public static void main(String[] args) {

		int[][] scores = { { 85, 90, 78, 92 }, { 88, 76, 95, 82 }, { 92, 88, 85, 90 } };
							//scores.length > 班級數(3)
		for (int i = 0 ; i < scores.length;i++) {
			
			double sum = 0 ;	//scores[i].length -> 考試次數(4)
			for (int j = 0 ; j < scores[i].length;j++) {
				
				sum += scores[i][j];
			}
		double avg = sum / scores[i].length; //
		System.out.println("第"+(i+1)+"班平均分數"+avg);
		}
		
	}

}
