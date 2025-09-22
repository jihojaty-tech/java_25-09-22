package day17;

import java.io.IOException;
import java.util.Scanner;

public class WordMain {

	public static void main(String[] args) throws IOException {
		Scanner sc = new Scanner(System.in);
		WordController wc = new WordController();
		
		
		int menu = 0;
		
		do {
			System.out.println("1.단어등록|2.단어검색|3.단어수정|4.단어출력|5.단어삭제|6.단어를 파일로 출력|7.종료");
			System.out.println("메뉴 선택 : ");
			menu = sc.nextInt();
			
			switch(menu) {
			case 1 :
				wc.insertWord(sc);
				break;
			case 2 :
				wc.searchWord(sc);
				break;
			case 3 :
				wc.modifyWord(sc);
				break;
			case 4 :
				wc.printWord();
				break;
			case 5 :
				wc.deleteWord(sc);
				break;
			case 6 :
				wc.fileWriter(sc);
				break;
			case 7 :
				System.out.println("종료합니다");
				break;
				default :
					System.out.println("없는 메뉴 입니다.");
			}
			
		}while(menu != 7);

	}

}
