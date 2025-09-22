package day02;

import java.util.Scanner;

public class Input01 {

	public static void main(String[] args) {
		// Input
		/* 콘솔 입력
		 * console input : 콘솔에서 값을 입력받는 것을 의미
		 * Scanner 클래스 : 객체를 생성시 new 키워드 사용
		 * 클래스타입 객체명 = new 클래스타입(값);
		 * 객체명.next() : 한 단어를 입력(공백포함x, 공백을 인지하면 값을 더 이상 가져오지 않음)
		 * 객체명.nextLine() : 여러 단어를 입력(공백포함,Enter를 인지해서 Enter 이전까지 값을 가져옴)
		 * 객체명.nextInt() : 정수 입력
		 * 객체명.nextDouble() : 실수 입력
		 * 객체명.next자료형() : 자료형에 맞는 값을 입력
		 * */
		/*
		String str = "abc"; //특별한 클래스
		//워낙 많이 쓰는 클래스라서 new 키워드 없이 생성 가능
		
		String str2 = new String();
		str2 = "awe"; //이렇게해도 상관은 없음
		*/
		/*
		Scanner scan = new Scanner(System.in);
		System.out.println("숫자입력>");
		int inputNum = scan.nextInt();
		System.out.println(inputNum+10);
		
		System.out.println("문자입력 >");
		String inputStr = scan.next(); //공백 전까지만 입력
		System.out.println("입력 받은 문자 : "+ inputStr);
		
		scan.nextLine(); //버퍼에 남아있는 값을 처리하는 용도
		
		System.out.println("여러문자입력>");
		String inputStr2 = scan.nextLine();
		System.out.println("입력 받은 문자 : "+ inputStr2);
		*/
		
		//입력을 받은 수가 짝수인지 홀수인지 판별하세요
		
		Scanner sc = new Scanner(System.in);
		System.out.println("숫자입력 :");
		int num = sc.nextInt();
		
		System.out.println((num % 2 == 0)? "짝수" : "홀수");
		//아래는 강사님 답
		System.out.println("숫자입력>");
		int num2 = sc.nextInt();
		String result = (num2 % 2 == 0)? "짝수" : "홀수";
		System.out.println(num2 +"는"+result);
		
		
		

	}

}
