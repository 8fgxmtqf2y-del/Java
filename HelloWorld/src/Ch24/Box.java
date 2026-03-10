package Ch24;

import java.util.ArrayList;
import java.util.List;

public class Box <T>{

//	集合與泛型
	private  T item;
	
	public Box (T item) {
		this.item = item;
	}
	
//	Getter
	public T getItem() {
		return item;
	}
//	Setter
	public void setItem() {
		this.item = item;
	}
	
	public void setItem(T t) { 
		item = t; 
	} 
	
		


}