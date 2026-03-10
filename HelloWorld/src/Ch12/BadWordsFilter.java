package Ch12;

public class BadWordsFilter {

	public static String filter(String text,String[] badWords) {
		String result = text;
		
		for(String word : badWords) {
			String stars = "*".repeat(word.length());
			result = result.replace(word, stars);
		}
		return result;
	}
	String text = "This is bad example";
	String[] badWords = {"bad"};
	String filtered = filter(text,badWords);
	
	public static void main(String[] args) {
        String text = "This is a bad and Evil example. BAD stuff!";
        String[] badWords = {"bad", "evil"};

        String filtered = filter(text, badWords);
        System.out.println("原文: " + text);
        System.out.println("過濾後: " + filtered);
    }
}
