package Ch14;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class Ch14Test {

	@Test
	void testAnimalCat() {
		Cat c = new Cat("Kitty");
		
		assertEquals("Kitty", c.name);
	}

}
