package CollectionFramework;

import java.util.*;

public class ArrayListDemo {
	public static void main(String[] args) {
		ArrayList<Integer> list = new ArrayList<>();
		list.add(10);
		list.add(20);
		list.add(230);
		list.add(40);
		System.out.println(list);
		
		list.add(1, 50);
		System.out.println(list);
	}
}
	