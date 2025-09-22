package day17;


import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;

public class WordController {
	private HashMap<String,List<String>> word = new HashMap<>();
	
	
	// 단어 등록
	public void insertWord(Scanner sc) {
		String finish;
		List<String> list = new ArrayList<>();		
		System.out.println("단어를 등록합니다");
		System.out.print("등록할 단어 : ");
		String word = sc.next();
		sc.nextLine();
		do{
		System.out.print("단어 뜻 : ");
		String mean = sc.nextLine();
		list.add(mean);
		System.out.println("단어 뜻 추가를 그만하시려면 (n)을 입력해주세요");
		finish = sc.nextLine();
		finish.toLowerCase();
		}while(!finish.equals("n"));
		
		this.word.put(word, list);
		System.out.println("단어 등록완료!!");
		
	}


	// 단어 검색
	public void searchWord(Scanner sc) {
		System.out.print("검색 단어 : ");
		String search = sc.next();
		if(word.containsKey(search)) {
			System.out.println("====검색결과====");
			System.out.println("검색단어 : "+ search + "\t검색결과 => 단어 : " + search + "\t뜻 : "+ word.get(search));
			return;
		}
		System.out.println("검색결과가 없습니다.");
		
	}


	// 단어 수정
	public void modifyWord(Scanner sc) {
		List<String> list2 = new ArrayList<>();
		System.out.print("수정할 단어 검색 : ");
		String searchWord = sc.next();
		if(!word.containsKey(searchWord)) {
			System.out.println("수정할 단어가 없습니다.");
			return;
		}
		String num = " ";
		sc.nextLine();
		do {
			System.out.println("수정할 뜻 입력 : ");
			String mean = sc.nextLine();
			list2.add(mean);
			System.out.println("단어수정을 종료하시려면 n을 입력해주세요.");
			num = sc.nextLine();
			num.toLowerCase();
		}while(!num.equals("n"));
		word.put(searchWord, list2);
		System.out.println("수정완료 !!");
		
	}



	// 전체 단어 출력
	public void printWord() {
		System.out.println("====등록된 단어 전체 출력====");
		int cnt = 0;
		for(String s : word.keySet()) {
			cnt++;
			System.out.println(cnt + ". 단어 : " + s + " 뜻 : " + word.get(s));
		}
		System.out.println("====전체 단어 출력 완료 !!====");
	}

	// 단어 삭제
	public void deleteWord(Scanner sc) {
		System.out.print("삭제할 단어 : ");
		String searchdeleteWord = sc.next();
		if(word.remove(searchdeleteWord) == null) {
			System.out.println("삭제할 단어가 없습니다.");
			return;
		}
		System.out.println("해당 단어 삭제완료!!");	
	}
	
	// 단어를 파일로 출력
	public void fileWriter(Scanner sc) throws IOException {
		String file = "D:\\web_0826_kmw\\memo\\wordfile.txt"; // 경로를 담을 변수
		FileWriter fw = new FileWriter(file); // 파일출력
		
			for(String s : word.keySet()) {
				// s 는 하나의 key
				String wordFile = ("단어 : " + s + " \t뜻 : " + word.get(s)+"\n");
				fw.write(wordFile);
			}
			System.out.println("단어출력완료!!");
			fw.close();
	}


	@Override
	public String toString() {
		return "단어 : " + word ;
	}

	public HashMap<String, List<String>> getWord() {
		return word;
	}

	public void setWord(HashMap<String, List<String>> word) {
		this.word = word;
	}


}
