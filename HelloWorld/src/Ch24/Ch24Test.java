package Ch24;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

import org.junit.jupiter.api.Test;

class Ch24Test {

	@Test
	void test1() {
		List<String> list = new ArrayList<>();
		list.add("Java");
	}

	@Test
	void test2() {
//		建立 ArrayList
		List<String> list = new ArrayList<>(List.of("A","B","C"));
		System.out.println(list.indexOf("B"));
		list.removeFirst();
		list.removeLast();
		System.out.println(list);
	}
	@Test
	void test3() {
		Set<String> set = new HashSet<>();
		set.add("A");
		set.add("B");
//		Set 不允許重複元素
		set.add("A");
		
		int count = set.size();
		System.out.println("集合的大小:"+count);
	}
	
	@Test
	void test4() {
		Set<Integer> set = new TreeSet<Integer>();
		set.add(5);
		set.add(1);
		set.add(3);
		
		System.out.println(set);
	}
	
	@Test
	void test5() {
		Map<String,String> map = new HashMap<>();
		map.put("TW", "Taiwan");
		String value = map.get("TW");
		
		System.out.println(value);
	}
	
	@Test
	void test6() {
		Map<String, String> map = new HashMap<>();
	    map.put("TW", "Taiwan");
	    map.put("JP", "Japan");
	    map.put("US", "USA");
	    
	    for(Map.Entry<String, String> entry : map.entrySet()) {
	    		String key =  entry.getKey();
	    		String value = entry.getKey();
	    		System.out.println(key + ":" + value);
	    }
	}
	
	 @Test
	 void test7() {
		 Product p1 = new Product(1,"Apple",10);
		 Product p2 = new Product(2,"Banana",5);
		 Product p3 = new Product(3,"Apple",10);
		 
		 Cart cart = new Cart();
		 
		 cart.addProduct(p1);
		 cart.addProduct(p2);
		 cart.addProduct(p3);
		 
		 cart.showCart();
		 System.out.println("------移除一個Apple-----");
		 cart.removeProduct(p1);
		 cart.showCart();
	    }
	
}
