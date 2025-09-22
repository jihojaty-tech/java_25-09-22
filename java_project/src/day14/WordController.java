package day14;

import java.util.HashMap;
import java.util.Scanner;

public class WordController {

	// map을 사용하여 단어를 저장
	private HashMap<String,String> map = new HashMap<>();
	public void addWord() {
		// 기본 단어 5가지 추가
		map.put("apple", "사과");
		map.put("banana", "바나나");
		map.put("kiwi", "키위");
		map.put("orange", "오렌지");
		map.put("dog", "강아지");
		map.put("cat", "고양이");
		
	}
	public void insertWord(Scanner sc) {
		// 단어 등록
		System.out.println("단어 : ");
		String word = sc.next();
		System.out.println("뜻 : ");
		sc.nextLine();
		String mean = sc.nextLine();
		
		map.put(word, mean);
		System.out.println("단어추가완료!");
	}

	public void searchWord(Scanner sc) {
		// 단어검색 
		System.out.println("검색 단어 : ");
		String word = sc.next();
		// containsKey : key가 map에 존재하는지 확인 => 있다면 true 없다면 false로 리턴
		if(map.containsKey(word)) {
			System.out.println("--검색결과--");
			System.out.println(word + " : "+map.get(word));
			return;
		}
		System.out.println("검색결과가 없습니다.");
		
	}


	public void modifyWord(Scanner sc) {
		// 단어 수정 set이 없음
		System.out.println("수정할 단어 : ");
		String word = sc.next();
		if(map.remove(word) != null) {
			System.out.println("수정할 단어가 없습니다.");
			return;
		}
		System.out.println("수정할 뜻 입력 :");
		sc.nextLine();
		String mean = sc.nextLine();
		map.put(word, mean);
		System.out.println("수정완료!!");
	}

	public void printWord(Scanner sc) {
		// 전체 단어 출력
		System.out.println("---단어장---");
		int cnt = 0;
		for(String s : map.keySet()) {
			cnt++;
			System.out.println(cnt + "." + s + " : " + map.get(s));
		}
		System.out.println("--------------");
		
	}

	public void deleteWord(Scanner sc) {
		// 단어 삭제
		System.out.println("삭제할 단어 : ");
		String word = sc.next();
		if(map.remove(word) != null) {
			System.out.println("삭제할 단어가 없습니다.");
			return;
		}
		System.out.println("삭제 완료 !");
		
	}
}
