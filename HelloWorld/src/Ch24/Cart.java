package Ch24;

import java.util.HashMap;
import java.util.Map;

public class Cart {
//	儲存商品與數量
	private Map<Product,Integer> item = new HashMap<>();
		
//	加入商品
	public void addProduct(Product p) {
		item.put(p, item.getOrDefault(p, 0) + 1 );
	}
	
//	移除商品
	public void removeProduct(Product p) {
		if(item.containsKey(p)) {
			int count = item.get(p) - 1;
			if(count <= 0) {
				item.remove(p);
			}else {
				item.put(p, count);
			}
		}
	}
	
//	顯示購物車
	public void showCart() {
		if(item.isEmpty()) {
			System.out.println("購物車是空的");
		}else {
			for(Map.Entry<Product, Integer>entry:item.entrySet()) {
				System.out.println(entry.getKey() + "x" + entry.getValue());
			}
		}
	}
}
