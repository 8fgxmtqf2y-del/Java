package Test1212;

public class Test004 {

	public static void main(String[] args) {

		int hr = 3725 / 3600;
		int min = (3725 % 3600) / 60;
		int s = (3725 % 3600) % 60;

		System.out.println(hr + "小時" + min + "分鐘" + s + "秒");
	}

}
