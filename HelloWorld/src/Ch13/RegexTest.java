package Ch13;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.junit.jupiter.api.Test;

class RegexTest {

	@Test
	void test() {
//		Java 字串需要用 \\d來表示一個反斜線,讓 Regex 引擎讀到 \d。

		String pattern = "\\d-\\d";
		System.out.println(pattern);
		
//		Email的格式
		Pattern p = Pattern.compile("\\w+@\\w+\\.com");
		Matcher m = p.matcher("132@dddd.com");
		
		while (m.find()) {
			// group() 取得剛剛找到的內容
			System.out.println(m.group());
		}
	}

}
