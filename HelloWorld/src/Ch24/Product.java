package Ch24;

import java.util.Objects;

public class Product {


	private int id;
	private String name;
	private int price;
	
	public Product(int id, String name, int price) {
		super();
		this.id = id;
		this.name = name;
		this.price = price;
	}
	
	public int getId() {
		return id;
	}
	public String getName() {
		return name;
	}
	public double getPrice() {
		return price;
	}
	
	// hashCode 與 equals (以 id 判斷是否同一商品)
	@Override
	public int hashCode() {
		return Objects.hash(id);
	}
	
	@Override
	public boolean equals(Object obj) {
		if(this == obj) return true;
		if(obj == null || getClass() != obj.getClass()) return false;
		Product product = (Product) obj;
		return this.id == product.id;
	}
	
	@Override
	public String toString() {
		return name + "(" + id + ")";
	}

}
