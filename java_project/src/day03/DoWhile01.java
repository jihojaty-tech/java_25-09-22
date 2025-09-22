package day03;

import java.util.Scanner;

public class DoWhile01 {

	public static void main(String[] args) {
		// do~while();
		// 실행문을 먼저 실행하고, 조건식을 나중에 비교하는 구문
		
		// 한 글자를 입력 받아 그 한 글자를 출력
		// 자료형을 char로 입력받기 힌트) sc.next().charAt(0); 
		// 'y' 를 입력받으면 종료
		
		Scanner sc = new Scanner(System.in);
		char ch;
		
		do {
			System.out.print("한글자 입력 : ");
			ch = sc.next().charAt(0);
		} while(ch != 'y');
		System.out.println("종료");
        
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
