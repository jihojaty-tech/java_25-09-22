package day14;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class MapEx01 {
	private String map;
	
	public MapEx01() { }
	
	// 단어등록
	public String menuIn(String map01,String map02,Scanner sc) { 
		Map<String,String> map1 = new HashMap<>();
		return map1.put(map01, map02);
	}
	
	public void menuSh(String sr, Scanner sc) {
		Map<String,String> map1 = new HashMap<>();
		System.out.println(map1.get(sr));
		
	}
	
	public void menuM(String str, String str1 , Scanner sc) {
		Map<String,String> map1 = new HashMap<>();
		System.out.println(map1.put(str, str1));
	}

	public void printMenu() {
		Map<String,String> map1 = new HashMap<>();
		for(String s : map1.keySet()) {
			System.out.println(s + " : " + map1.get(s));
		}
	}
	public void menuDel(String s1, String s2 , Scanner sc) {
		Map<String,String> map1 = new HashMap<>();
		System.out.println(map1.remove(s1, s2));
		if(!map1.remove(s1, s2)) {
			System.out.println("없는 단어 입니다.");
		}
	}
	
	
	public String getMap() {
		return map;
	}



	public void setMap(String map) {
		this.map = map;
	}



	public static void main(String[] args) {
		// map을 활용한 단어장 프로그램 작성
		/* 1.단어등록|2.단어검색|3.단어수정|4.단어출력|5.단어삭제|6.종료
		 * WordController 생성하여 Map을 멤버변수로 선언하며
		 * 메서드로 구현
		 * 기본단어 5가지 등록
		 * */
		
	}

}
