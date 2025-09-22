package day14;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public class List03 {

	public static void main(String[] args) {
		/* 과일 5개 정도 저장하고 list 출력
		 * */
		
		List<String> list = new ArrayList<>();
		list.add("사과");
		list.add("수박");
		list.add("망고");
		list.add("배");
		list.add("귤");
		
		System.out.println(list);
		
		// 일반 for문 출력
		for(int i = 0; i < list.size(); i++) {
			System.out.println(list.get(i));
		}
		
		System.out.println("-----------------");
		
		// 향상된 for문 출력
		for(String i : list) {
			System.out.println(i);
		}
		
		System.out.println("-----------------");
		
		// Iterator 출력
		Iterator<String> it = list.iterator();
		while(it.hasNext()) {
			System.out.println(it.next());
		}
		
		System.out.println("-----------------");
		Collections.sort(list);
		System.out.println(list);
	}

}
